/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

import homeway.exceptions.*;
import dataStructures.*;


public class HomewayClass implements Homeway, Serializable {

    private Bounds currentBounds; 
    private String currentAreaName;


    public HomewayClass() {
        this.currentBounds = null;
        this.currentAreaName = null;
    }

    /**
     * Checks if a serialized bounds file exists for the given area name.
     * @param name - The name of the area to check
     * @return true if the file exists, false otherwise
     */
    private boolean boundsFileExists(String name) {
        name += ".ser";
        File fileInDir = new File(name.toLowerCase());
        return fileInDir.exists();
    }

    @Override
    public boolean boundsExist(){
        return currentBounds != null;
    }

    @Override
    public void bounds(
            long topCornerLat,
            long topCornerLon,
            long bottomCornerLat,
            long bottomCornerLon,
            String areaName) throws BoundAlreadyExists, InvalidBounds
    {
        String boundsName = areaName;
        areaName = areaName.replace(" ", "_").toLowerCase();
        if (topCornerLat <= bottomCornerLat || topCornerLon >= bottomCornerLon) throw new InvalidBounds();
        if(boundsFileExists(areaName)) throw new BoundAlreadyExists();
        if(currentAreaName!=null)
            if(currentAreaName.equals(areaName))
                throw new BoundAlreadyExists();

        try {save();} catch (CurrentBoundsNotDefined ignored) {}

        Bounds newBounds = new BoundsClass(boundsName, topCornerLat, topCornerLon, bottomCornerLat, bottomCornerLon);
        currentAreaName = areaName;
        currentBounds = newBounds;
    }

    @Override
    public String save() throws CurrentBoundsNotDefined {
        if (currentBounds == null) throw new CurrentBoundsNotDefined();
        try (ObjectOutputStream oos = new ObjectOutputStream( new FileOutputStream(String.format("%s.ser", currentAreaName.toLowerCase())))) {
            oos.writeObject(currentBounds);
            oos.flush();
        } catch (IOException e) {
            e.printStackTrace();
        }
        return currentBounds.getAreaName();
    }

    @Override
    public String load(String areaName) throws BoundNotFound {
        areaName = areaName.replace(" ", "_").toLowerCase();
        if (!boundsFileExists(areaName)) throw new BoundNotFound();
        
        try {save();} catch (CurrentBoundsNotDefined ignored) {}

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(String.format("%s.ser", areaName)))) {
            Bounds bounds = (Bounds) ois.readObject();
            ois.close();
            currentBounds = bounds;
            currentAreaName = areaName;
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return currentBounds.getAreaName();
    }

    @Override
    public void service(String type, long lat, long lon, int price, int value, String name) throws InvalidServiceType, ServiceOutsideBounds, InvalidServicePrice, InvalidDiscountPrice, InvalidCapacity, ServiceAlreadyExists {
        ServiceType serviceType;
        try {
            serviceType = ServiceType.fromString(type); 
        } catch (IllegalArgumentException e) {
            throw new InvalidServiceType();
        }

        if (!currentBounds.isInside(lat, lon)) throw new ServiceOutsideBounds(); // make these checks inside the services
        if (price<=0) throw new InvalidServicePrice(serviceType);
        
        Service service = null;
        switch (serviceType) {
            case LODGING -> service = new LodgingClass(name, serviceType, lat, lon, price, value);
            case LEISURE -> service = new LeisureClass(name, serviceType, lat, lon, price, value);
            case EATING -> service = new EatingClass(name, serviceType, lat, lon, price, value);
        }

        currentBounds.addService(service);

    }


    @Override
    public Iterator<Service> services() throws NoServicesException {
        Iterator<Service> it = currentBounds.servicesIterator();
        if (!it.hasNext()) throw new NoServicesException(null);
        return it;
    }


    @Override
    public String student(String type, String name, String country, String home) throws InvalidStudentType, InvalidLodgingException, StudentAlreadyExistsException, ServiceIsFullException {
        StudentType studentType;
        try {
            studentType = StudentType.fromString(type); 
        } catch (IllegalArgumentException e) {
            throw new InvalidStudentType();
        }
        Student student;
        Service lodging = null;

        try {
            lodging = currentBounds.getService(home);
        } catch (InvalidServiceException ignored){}

        if (lodging == null){
            throw new InvalidLodgingException();
        }

        if(lodging.getType() != ServiceType.LODGING){
            throw new InvalidLodgingException();
        }

        switch (studentType) {
            case THRIFTY -> student = new ThriftyStudentClass(name, studentType, country, lodging);
            case OUTGOING -> student = new OutgoingStudentClass(name, studentType, country, lodging);
            case BOOKISH -> student = new BookishStudentClass(name, studentType, country, lodging);
            default -> student = null;
        } 
        if(((LodgingClass) lodging).isFull()){
            throw new ServiceIsFullException(null);
        }
        currentBounds.addStudent(student);
        ((LodgingClass) lodging).addStudent(student);
        return student.getName();
    }

    @Override
    public String leave(String studentName) throws StudentNotFound {
        Student student = currentBounds.getStudent(studentName);
        studentName = student.getName();
        currentBounds.removeStudent(student);
        return studentName;
    }

    @Override
    public Iterator<Student> students(String country) {
        return currentBounds.studentsIterator(country);
    }

    @Override
    public GoRecord go(String studentName, String serviceName) throws StudentNotFound, UnknownServiceException, InvalidServiceException, StudentAlreadyAtServiceException, ServiceIsFullException {
        Student student;
        Service service;
        try {
            service = currentBounds.getService(serviceName);
        } catch (InvalidServiceException e) {service = null;}

        if (service == null){ 
            throw new UnknownServiceException();
        }
        
        try {
            student = currentBounds.getStudent(studentName);
        } catch (StudentNotFound e) {
            throw new StudentNotFound();
        }
        if(service.getType() == ServiceType.LODGING){
            throw new InvalidServiceException(service);
        }
        if(currentBounds.getStudentLoc(studentName).equals(service)){
            throw new StudentAlreadyAtServiceException(student);
        }
        if(service.getType() == ServiceType.EATING){
            if(((EatingClass) service).isFull()){
                throw new ServiceIsFullException(service);
            }
        }
        if(student.getLocation().getType().equals(ServiceType.EATING)){
            ((EatingClass) student.getLocation()).removeStudent(student);
        }
        if(service.getType().equals(ServiceType.EATING)){
            ((EatingClass) service).addStudent(student);
        }
        currentBounds.changeStudentLoc(student, service);

        if (student.getType().equals(StudentType.THRIFTY))
            if (((ThriftyStudentClass) student).getCheapest(service.getType().getValue()) == null){
                return new GoRecord(student,false);
            } else if(student.getType().equals(StudentType.THRIFTY) && ((ThriftyStudentClass) student).getCheapest(service.getType().getValue()).getPrice() < service.getPrice()){
                return new GoRecord(student, true);
            }
        return new GoRecord(student, false);
    }

    @Override
    public StudentGetter move(String studentName, String serviceName) throws StudentNotFound, LodgingNotFound, MoveNotAcceptableException, StudentAlreadyAtServiceException, ServiceIsFullException {
        Student student;
        Service service;
        try {
            service = currentBounds.getService(serviceName);
        } catch (InvalidServiceException e) {service = null;}
        if (service == null){
            throw new LodgingNotFound();
        }
        try {
            student = currentBounds.getStudent(studentName);
        } catch (StudentNotFound e) {
            throw new StudentNotFound();
        }

        if(student.getHome().equals(service)){
            throw new StudentAlreadyAtServiceException(student);
        }
        if(((LodgingClass) service).isFull()){
            throw new ServiceIsFullException(service);
        }
        if(student.getType() == StudentType.THRIFTY){
            ThriftyStudentClass thriftyStudent = (ThriftyStudentClass) student;
            if(thriftyStudent.getHome().getPrice() < service.getPrice()){
                throw new MoveNotAcceptableException();
            }
        }

        currentBounds.changeStudentHome(student, service);
        currentBounds.changeStudentLoc(student, service);
        return student;
    }

    @Override
    public UsersRecord users(String serviceName) throws UnknownServiceException, ServiceDoesNotControl {
        Service service;
        try {
            service = currentBounds.getService(serviceName);
        } catch (InvalidServiceException e) {service = null;}

        if (service == null){ 
            throw new UnknownServiceException();
        }

        if (service.getType() == ServiceType.LEISURE)
            throw new ServiceDoesNotControl(service);


        if (service.getType() == ServiceType.LODGING)
            return new UsersRecord(((LodgingClass) service).getStudents(), service.getName());

        return new UsersRecord(((EatingClass) service).getStudents(), service.getName());
    }

    @Override
    public StudentGetter where(String name) throws StudentNotFound {
        return currentBounds.getStudent(name);
    }

    @Override
    public Iterator<Service> visited(String name) throws StudentNotFound, IsThriftyStudentException, NoServicesException {
        return currentBounds.visitedIterator(name);
    }

    @Override
    public void star(String serviceName, int score, String description) throws InvalidServiceException{
        currentBounds.evalService(serviceName, score, description);
    }

    @Override
    public Iterator<Service> ranking() {
        return currentBounds.rankingServicesIterator();
    }

    @Override
    public Iterator<Service> ranked(String studentName, String type, int avgEval) throws InvalidStars, StudentNotFound, InvalidServiceType, NoServicesOfType, NoServicesException {
        if (avgEval>5 || avgEval<1) {
            throw new InvalidStars();
        }
        Student student = currentBounds.getStudent(studentName);
        ServiceType serviceType;
        try {
            serviceType = ServiceType.fromString(type);
        } catch (IllegalArgumentException e) {throw new InvalidServiceType();}

        return currentBounds.rankedServicesIterator(student, serviceType, avgEval);
    }


    @Override
    public Iterator<Service> tag(String tag) {
        char[] tagChars = tag.toCharArray();
        return currentBounds.getServicesWithTag(tagChars);
    }


    @Override
    public ServiceGetter find(String studentName, String serviceType) throws InvalidServiceType, StudentNotFound, NoServicesOfType {
        ServiceType type;
        try {
            type = ServiceType.fromString(serviceType);
        } catch (IllegalArgumentException e) {throw new InvalidServiceType();}
        Student student = currentBounds.getStudent(studentName);
        return currentBounds.getRelevantService(student, type);
    }

}