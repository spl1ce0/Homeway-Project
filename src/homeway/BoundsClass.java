/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */

package homeway;

import dataStructures.*;
import homeway.exceptions.*;

import java.io.*;


public class BoundsClass implements Bounds, Serializable {
    private final int LODGING = 0;
    private final int EATING = 1;
    private final int LEISURE = 2;
    private String areaName;
    private long[] topCorner;
    private long[] bottomCorner;
    private SortedList<Service> allRankedServices;
    private List<SinglyLinkedList<Service>>[] rankedServices; // ListInArray of SinglyLinkedLists
    private SortedMap<Integer, Service> registerOrderServices; //RBSortedMap
    private Map<String, Service> services; // SepChainHashTable
    private SortedMap<String, Student> nameOrderStudents; // RBSortedMap
    private SortedMap<Integer, Student> registerOrderStudents; //RBSortedMap
    private Map<String, Student> students; // SepChainHashTable

    @SuppressWarnings("unchecked")
    public BoundsClass(String areaName, long topCornerLat, long topCornerLon, long bottomCornerLat, long bottomCornerLon) {
        this.areaName = areaName;
        this.topCorner = new long[]{topCornerLat, topCornerLon};
        this.bottomCorner = new long[]{bottomCornerLat, bottomCornerLon};
        this.registerOrderServices = new RBSortedMap<Integer, Service>();
        this.nameOrderStudents = new RBSortedMap<String, Student>();
        this.registerOrderStudents = new RBSortedMap<Integer, Student>();
        this.services = new SepChainHashTable<String, Service>();
        this.students = new SepChainHashTable<String, Student>();
        this.rankedServices = new List[]{new ListInArray<SinglyLinkedList<Service>>(5), new ListInArray<SinglyLinkedList<Service>>(5), new ListInArray<SinglyLinkedList<Service>>(5)};
        for (int j = 0; j<3;j++){
            for (int i = 0; i < 5; i++) {
                this.rankedServices[j].addLast(new SinglyLinkedList<Service>());
            }
        }
        this.allRankedServices = new SortedDoublyLinkedList<Service>(new ServicesComparator());

    }


    @Override
    public String getAreaName(){
        return areaName;
    }

    @Override
    public boolean isInside(long latitude, long longitude) {
        if (topCorner[0]>=latitude && latitude>=bottomCorner[0])
            return topCorner[1] <= longitude && longitude <= bottomCorner[1];
        return false;
    }

    @Override
    public void addService(Service service) throws ServiceAlreadyExists {
        Service s = services.get(service.getName().toLowerCase());
        if (s != null) throw new ServiceAlreadyExists(s);
        services.put(service.getName().toLowerCase(), service);
        SinglyLinkedList<Service> list = null;
        switch (service.getType()) {
            case LODGING -> list = rankedServices[this.LODGING].get(3);
            case EATING -> list = rankedServices[this.EATING].get(3);
            case LEISURE -> list = rankedServices[this.LEISURE].get(3);
        }
        allRankedServices.add(service);
        list.addLast(service);
        registerOrderServices.put(registerOrderServices.size(), service);
    }

    @Override
    public Iterator<Service> servicesIterator() {
        return registerOrderServices.values();
    }


    @Override
    public void addStudent(Student student) throws StudentAlreadyExistsException {
        Student s = students.get(student.getName().toLowerCase());
        if(s != null) throw new StudentAlreadyExistsException(s);
        if(student.getType().equals(StudentType.OUTGOING)){
            ((OutgoingStudentClass) student).addVisitedService(student.getHome());
        }
        students.put(student.getName().toLowerCase(), student);
        registerOrderStudents.put(registerOrderStudents.size(), student);
        nameOrderStudents.put(student.getName().toLowerCase(), student);
    }
    
    @Override
    public Student getStudent(String name) throws StudentNotFound {
        Student student =  students.get(name.toLowerCase());
        if(student == null) throw new StudentNotFound();
        return student;
    }

    @Override
    public void removeStudent(Student student) {

        Student studentToRemove = students.get(student.getName().toLowerCase());
        Service service = student.getLocation();
        if(service.getType().equals(ServiceType.LODGING)){
            ((LodgingClass) service).removeStudent(student);
        } else if(service.getType().equals(ServiceType.EATING)){
            ((EatingClass) service).removeStudent(student);
        }
        Iterator<Map.Entry<Integer, Student>> it = registerOrderStudents.iterator();
        int index = 0;
        while(it.hasNext()){
            Map.Entry<Integer, Student> entry = it.next();
            if(entry.value() == studentToRemove) {
                index = entry.key();
                break;
            }
        }
        registerOrderStudents.remove(index);
        students.remove(studentToRemove.getName().toLowerCase());
        nameOrderStudents.remove(student.getName().toLowerCase());
    }

    @Override
    public Iterator<Student> studentsIterator(String country) {
        
        if (country.equals("all")) return nameOrderStudents.values();
        Predicate<Student> criteria = new IsFromCountry(country);
        return new FilterIterator<>(registerOrderStudents.values(), criteria);
    }

    @Override
    public void changeStudentLoc(Student student, Service service) {

        student.setLocation(service);
        if(student.getType().equals(StudentType.THRIFTY) && service.getType() != ServiceType.LEISURE ){
            if (((ThriftyStudentClass) student).getCheapest(service.getType().getValue()) == null)
                ((ThriftyStudentClass) student).setCheapest(service);
            if (((ThriftyStudentClass) student).getCheapest(service.getType().getValue()).getPrice() > service.getPrice()){
                ((ThriftyStudentClass) student).setCheapest(service);
            }
        } else if (student.getType().equals(StudentType.BOOKISH) && service.getType() == ServiceType.LEISURE) {
            ((BookishStudentClass) student).addVisitedService(service);
        } else if (student.getType().equals(StudentType.OUTGOING)) {
            ((OutgoingStudentClass) student).addVisitedService(service);
        }
    }

    @Override
    public void changeStudentHome(Student student, Service home){
        ((LodgingClass) student.getHome()).removeStudent(student);
        ((LodgingClass)home).addStudent(student);
        student.setHome(home);
        if(student.getType().equals(StudentType.OUTGOING)){
            ((OutgoingStudentClass) student).addVisitedService(home);
        }
    }

    @Override
    public Service getStudentLoc (String studentName) throws StudentNotFound {
        Student student = getStudent(studentName);
        return student.getLocation();
    }

    @Override
    public Iterator<Service> visitedIterator(String name) throws StudentNotFound, IsThriftyStudentException, NoServicesException {
        Student student;
        List<Service> visited;
        student = getStudent(name);

        switch (student.getType()) {
            case BOOKISH:
                visited = ((BookishStudentClass) student).getVisitedServices();
                break;
            case OUTGOING:
                visited = ((OutgoingStudentClass) student).getVisitedServices();
                break;
            case THRIFTY:
                throw new IsThriftyStudentException(student);
            default:
                visited = null;
        }
        if (visited.isEmpty()) {
            throw new NoServicesException(student);
        }
        return visited.iterator();
    }

    @Override
    public Service getService(String serviceName) throws InvalidServiceException{
        Service service = services.get(serviceName.toLowerCase());
        if (service == null) throw new InvalidServiceException(service);
        return service;
    }

    @Override
    public void evalService(String serviceName, int score, String description) throws InvalidServiceException {
        Service service = getService(serviceName);

        if (service == null) throw new InvalidServiceException(service);
        int currentEval = service.getAverageEval();
        char[] descriptionChars = description.toLowerCase().toCharArray();
        Evaluation eval = new EvaluationClass(score, descriptionChars);
        service.addEvaluation(eval);
        int newEval = service.getAverageEval();
        if (currentEval != newEval) {
            allRankedServices.remove(service);
            allRankedServices.add(service);

            SinglyLinkedList<Service> list = getRankedServiceList(service, currentEval - 1);
            int index = list.indexOf(service);
            if(index!=-1) list.remove(index);
            SinglyLinkedList<Service> updatedList = getRankedServiceList(service, newEval - 1);
            updatedList.addLast(service);
        }
    }

    /**
     * Helper method to retrieve the specific list for a service type and rating.
     * @param service - The service object (used for its type)
     * @param value - The rating bucket index (typically stars - 1)
     * @return The SinglyLinkedList of services for that type and rating
     */
    private SinglyLinkedList<Service> getRankedServiceList(Service service, int value) {
        SinglyLinkedList<Service> list = null;
        switch (service.getType()) {
            case LODGING -> list = rankedServices[this.LODGING].get(value);
            case EATING -> list = rankedServices[this.EATING].get(value);
            case LEISURE -> list = rankedServices[this.LEISURE].get(value);
        }
        return list;
    }

    @Override
    public Iterator<Service> rankingServicesIterator() {
        return this.allRankedServices.iterator();
    }

    @Override
    public Iterator<Service> rankedServicesIterator(Student student, ServiceType serviceType, int avgEval) throws NoServicesOfType, NoServicesException {
        return switch (serviceType) {
            case LODGING -> closeServicesIterator(student, avgEval, LODGING);
            case EATING -> closeServicesIterator(student, avgEval, EATING);
            case LEISURE -> closeServicesIterator(student, avgEval, LEISURE);
        };
    }

    /**
     * Helper method to find services with a specific rating and order them by proximity/preference.
     * @param student - The student requesting the services
     * @param avgEval - The target average evaluation
     * @param serviceType - The type of service to look for (as an integer constant)
     * @return An Iterator of services sorted by proximity
     * @throws NoServicesOfType - if no services of that type exist at all
     * @throws NoServicesException - if no services with the specific rating exist
     */
    private Iterator<Service> closeServicesIterator(Student student, int avgEval, int serviceType) throws NoServicesOfType, NoServicesException {
        Comparator<Service> comparator = new RankedServicesComparator(student);
        List<Service> closeServices = new DoublyLinkedList<>();

        boolean serviceOfTypeExists = false;
        for(int i= 0; i < 5 && !serviceOfTypeExists; i++){
            if(!rankedServices[serviceType].get(i).isEmpty()) serviceOfTypeExists = true;
        }
        if(!serviceOfTypeExists) throw new NoServicesOfType();

        Iterator<Service> it = rankedServices[serviceType].get(avgEval - 1).iterator();
        if (!it.hasNext()) throw new NoServicesException(null);
        Service closestService = it.next();
        closeServices.addFirst(closestService);
        while(it.hasNext()){
            Service service = it.next();
            if (comparator.compare(service, closestService) == 0) {
                closeServices.addLast(service);
            } else if (comparator.compare(service, closestService) > 0) {
                closeServices = new DoublyLinkedList<>();
                closeServices.addLast(service);
                closestService = service;
            }
        }
        return closeServices.iterator();
    }

    @Override
    public Iterator<Service> getServicesWithTag(char[] tag) {
        Predicate<Service> criteria = new ServiceHasTag(tag);
        return new FilterIterator<>(registerOrderServices.values(), criteria);
    }

    @Override
    public Service getRelevantService(Student student, ServiceType serviceType) throws NoServicesOfType {
        Service serviceToReturn;

        if (student.getType() == StudentType.THRIFTY) {
            serviceToReturn = selectService(
                    servicesIterator(),
                    serviceType,
                    new CheaperComparator()
            );
        } else {
            serviceToReturn = selectService(
                    rankingServicesIterator(),
                    serviceType,
                    new ServicesComparator()
            );
        }
        if (serviceToReturn == null) throw new NoServicesOfType();
        return serviceToReturn;
    }

    /**
     * Generic helper method to find the "best" service from an iterator based on a given comparator.
     * It iterates through the provided iterator and keeps track of the best match found so far.
     * @param it - The iterator of services to search through
     * @param type - The service type filter
     * @param comparator - The comparator defining the criteria for "best"
     * @return The best matching service, or null if none found
     */
    private Service selectService(Iterator<Service> it, ServiceType type, Comparator<Service> comparator) {
        Service bestMatch = null;

        while (it.hasNext()) {
            Service current = it.next();

            if (current.getType() == type) {
                if (bestMatch == null || comparator.compare(current, bestMatch) < 0) {
                    bestMatch = current;
                }
            }
        }
        return bestMatch;
    }

}