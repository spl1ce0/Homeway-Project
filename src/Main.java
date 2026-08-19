/**
 * @author Marcelo Aires Moreira - 70341
 * @author Miguel Fialho Félix - 71658
 */


import java.util.Scanner;
import dataStructures.*;
import homeway.*;
import homeway.exceptions.*;


public class Main {

    private static final String EXIT_COMMAND_STRING = "Bye!";
    private static final String UNKNOWN_COMMAND_STRING = "Unknown command. Type help to see available commands.";
    private static final String HELP_COMMAND_STRING = """
            bounds - Defines the new geographic bounding rectangle
            save - Saves the current geographic bounding rectangle to a text file
            load - Load a geographic bounding rectangle from a text file
            service - Adds a new service to the current geographic bounding rectangle. The service may be eating, lodging or leisure
            services - Displays the list of services in current geographic bounding rectangle, in order of registration
            student - Adds a student to the current geographic bounding rectangle
            students - Lists all the students or those of a given country in the current geographic bounding rectangle, in alphabetical order of the student's name
            leave - Removes a student from the the current geographic bounding rectangle
            go - Changes the location of a student to a leisure service, or eating service
            move - Changes the home of a student
            users - List all students who are in a given service (eating or lodging)
            star - Evaluates a service
            where - Locates a student
            visited - Lists locations visited by one student
            ranking - Lists services ordered by star
            ranked - Lists the service(s) of the indicated type with the given score that are closer to the student location
            tag - Lists all services that have at least one review whose description contains the specified word
            find - Finds the most relevant service of a certain type, for a specific student
            help - Shows the available commands
            exit - Terminates the execution of the program""";


    // Constants for command line arguments
    private static final String EXIT_COMMAND = "exit";
    private static final String HELP_COMMAND = "help";
    private static final String BOUNDS_COMMAND = "bounds";
    private static final String SAVE_COMMAND = "save";
    private static final String LOAD_COMMAND = "load";
    private static final String SERVICE_COMMAND = "service";
    private static final String SERVICES_COMMAND = "services";
    private static final String STUDENT_COMMAND = "student";
    private static final String LEAVE_COMMAND = "leave";
    private static final String STUDENTS_COMMAND = "students";
    private static final String GO_COMMAND = "go";
    private static final String MOVE_COMMAND = "move";
    private static final String USERS_COMMAND = "users";
    private static final String WHERE_COMMAND = "where";
    private static final String VISITED_COMMAND = "visited";
    private static final String STAR_COMMAND = "star";
    private static final String RANKING_COMMAND = "ranking";
    private static final String RANKED_COMMAND = "ranked";
    private static final String TAG_COMMAND = "tag";
    private static final String FIND_COMMAND = "find";

    // Constants for messages
    private static final String BOUNDS_CREATED = "%s created.\n";
    private static final String INVALID_BOUND = "Invalid bounds.";
    private static final String BOUND_ALR_EXISTS = "Bounds already exists. Please load it!";
    private static final String BOUNDS_NOT_DEFINED = "System bounds not defined.";
    private static final String AREA_SAVED = "%s saved.\n";
    private static final String AREA_NOT_EXIST = "Bounds %s does not exists.\n";
    private static final String BOUNDS_LOADED = "%s loaded.\n";

    private static final String ADDED_SERVICE = "%s %s added.\n";
    private static final String INVALID_SERVICE = "%s is not a valid service!\n";
    private static final String INVALID_LOCATION = "Invalid location!";
    private static final String INVALID_PRICE = "Invalid %s price!\n";
    private static final String INVALID_DISCOUNT = "Invalid discount price!";
    private static final String INVALID_CAPACITY = "Invalid capacity!";
    private static final String SERVICE_ALR_EXISTS = "%s already exists!\n";

    private static final String LIST_SERVICES = "%s: %s (%d, %d).\n";
    private static final String NO_SERVICES = "No services yet!";

    private static final String ADDED_STUDENT = "%s added.\n";
    private static final String INVALID_STUDENT_TYPE = "Invalid student type!";
    private static final String LODGING_NOT_EXIST = "lodging %s does not exist!\n";


    private static final String HAS_LEFT = "%s has left.\n";
    private static final String NAME_NOT_EXIST = "%s does not exist!\n";

    private static final String LIST_STUDENTS = "%s: %s at %s.\n";
    private static final String NO_STUDENTS =  "No students yet!";
    private static final String NO_STUDENTS_FROM = "No students from %s!\n";

    private static final String IS_NOW_AT = "%s is now at %s.";
    private static final String IS_DISTRACTED = " %s is distracted!\n";
    private static final String UNKNOWN_LOCATION = "Unknown %s!\n";
    private static final String STUDENT_NOT_EXIST = "%s does not exist!\n";
    private static final String EATING_FULL = "%s %s is full!\n";
    private static final String STUDENT_ALREADY_THERE = "Already there!";

    private static final String LODGING_FULL = "lodging %s is full!\n";
    private static final String MOVE_NOT_ACCEPTED = "Move is not acceptable for %s!\n";
    private static final String INVALID_ORDER = "This order does not exists!";
    private static final String STUDENT_ALREADY_EXISTS = "%s already exists!\n";
    private static final String STUDENT_AT = "%s is at %s %s (%d, %d).\n";
    private static final String LIST_VISITED = "%s\n";
    private static final String IS_THRIFTY = "%s is thrifty!\n";
    private static final String NO_SERVICES_VISITED = "%s has not visited any locations!\n";
    private static final String SERVICE_NOT_EXIST = "%s does not exist!\n";
    private static final String SERVICES_NOT_CONTROL = "%s does not control student entry and exit!\n";
    private static final String USERS = "%s: %s\n";
    private static final String INVALID_EVALUATION = "Invalid evaluation!";
    private static final String LIST_RANKING = "Services sorted in descending order";
    private static final String NO_TAGGED_SERVICES = "There are no services with this tag!\n";
    private static final String LIST_TAGGED = "%s %s\n";
    private static final String SERVICE_EVALUATED = "Your evaluation has been registered!";
    private static final String LIST_RANKED = "%s services closer with %d average\n";
    private static final String NO_SERVICES_OF_TYPE = "No %s services!\n";
    private static final String NO_SERVICES_WITH_AVG = "No %s services with average!\n";
    private static final String INVALID_SERVICE_TYPE = "Invalid service type!";
    private static final String IS_NOW_HOME = "lodging %s is now %s's home. %s is at home.\n" ;
    private static final String THAT_IS_HOME = "That is %s's home!\n";
    private static final String NO_STUDENTS_ON = "No students on %s!\n";
    private static final String INVALID_STARS = "Invalid stars!";
    private static final String FIND = "%s\n";


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        Homeway app = new HomewayClass();
        commandLine(in, app);
        in.close();
    }


    private static void commandLine(Scanner in, Homeway app){
        boolean exit = false;
        String command;
        do{
            command = in.next().toLowerCase();
            switch (command) {
                case EXIT_COMMAND -> {exit(app); exit = true;continue;}
                case HELP_COMMAND -> {
                    help();continue;
                }
                case BOUNDS_COMMAND -> {
                    bounds(in, app); continue;
                }
                case SAVE_COMMAND -> {
                    save(app);continue;
                }
                case LOAD_COMMAND -> {
                    load(in, app);continue;}
                default -> {}
            }
            if(!app.boundsExist()) {
                System.out.println(BOUNDS_NOT_DEFINED);
                in.nextLine();
                continue;
            }
            switch (command) {
                case SERVICE_COMMAND -> service(in, app);
                case SERVICES_COMMAND -> services(app);
                case STUDENT_COMMAND -> student(in, app);
                case LEAVE_COMMAND -> leave(in, app);
                case STUDENTS_COMMAND -> students(in, app);
                case GO_COMMAND -> go(in, app);
                case MOVE_COMMAND -> move(in, app);
                case USERS_COMMAND -> users(in, app);
                case WHERE_COMMAND -> where(in, app);
                case VISITED_COMMAND -> visited(in, app);
                case STAR_COMMAND -> star(in, app);
                case RANKING_COMMAND -> ranking(app);
                case RANKED_COMMAND -> ranked(in, app);
                case TAG_COMMAND -> tag(in, app);
                case FIND_COMMAND -> find(in, app);
                default -> unknown();
            }
        } while (!exit);
    }

    private static void unknown() {
        System.out.println(UNKNOWN_COMMAND_STRING);
    }

    private static void help() {
        System.out.println(HELP_COMMAND_STRING);
    }

    private static void exit(Homeway app) {
        try {app.save();}
        catch (CurrentBoundsNotDefined ignored) {}
        System.out.println(EXIT_COMMAND_STRING);
    }

    private static void bounds(Scanner in, Homeway app) {
        long topCornerLat = in.nextLong();
        long topCornerLon = in.nextLong();
        long bottomCornerLat = in.nextLong();
        long bottomCornerLon = in.nextLong();
        String areaName = in.nextLine().strip();
        try {
            app.bounds(topCornerLat, topCornerLon, bottomCornerLat, bottomCornerLon, areaName);
            System.out.printf(BOUNDS_CREATED, areaName);
        } catch (InvalidBounds e) {
            System.out.println(INVALID_BOUND);
        } catch (BoundAlreadyExists e) {
            System.out.println(BOUND_ALR_EXISTS);
        }
    }

    private static void save(Homeway app) {
        try {
            String areaSaved = app.save();
            System.out.printf(AREA_SAVED, areaSaved);
        } catch (CurrentBoundsNotDefined e) {
            System.out.println(BOUNDS_NOT_DEFINED);
        }
    }

    private static void load(Scanner in, Homeway app) {
        String areaName = in.nextLine().strip();
        try {
            String name = app.load(areaName);
            System.out.printf(BOUNDS_LOADED, name);
        } catch (BoundNotFound e) {
            System.out.printf(AREA_NOT_EXIST, areaName);
        }
    }

    private static void service(Scanner in, Homeway app) {
        String type = in.next().toLowerCase();
        long lat = in.nextLong();
        long lon = in.nextLong();
        int price = in.nextInt();
        int value = in.nextInt();
        String name = in.nextLine().strip();
        try {
            app.service(type, lat, lon, price, value, name);
            System.out.printf(ADDED_SERVICE, type, name);
        } catch (InvalidServiceType e) {
            System.out.println(INVALID_SERVICE_TYPE);
        } catch (ServiceOutsideBounds e) {
            System.out.println(INVALID_LOCATION);
        } catch(InvalidServicePrice e) {
            if (e.getType() == ServiceType.EATING)
                System.out.printf(INVALID_PRICE, "menu");
            else if (e.getType() == ServiceType.LODGING)
                System.out.printf(INVALID_PRICE, "room");

        } catch(InvalidDiscountPrice e) {
            System.out.println(INVALID_DISCOUNT);
        } catch(InvalidCapacity e) {
            System.out.println(INVALID_CAPACITY);
        } catch(ServiceAlreadyExists e) {
            System.out.printf(SERVICE_ALR_EXISTS, e.getService().getName());
        }
    }

    private static void services(Homeway app){
        try {
            Iterator<Service> it = app.services();
            while(it.hasNext()){
                ServiceGetter service = it.next();
                System.out.printf(LIST_SERVICES, service.getName(), service.getType().getValue(), service.getLoc()[0], service.getLoc()[1]);
            }
        } catch (NoServicesException e){
            System.out.println(NO_SERVICES);
        }
    }

    private static void student(Scanner in, Homeway app){
        String type = in.nextLine().strip();
        String name = in.nextLine();
        String country = in.nextLine();
        String home = in.nextLine();
        try{
            String studentRealName = app.student(type, name, country, home);
            System.out.printf(ADDED_STUDENT, studentRealName);
        } catch (InvalidStudentType e){
            System.out.println(INVALID_STUDENT_TYPE);
        } catch (InvalidLodgingException e){
            System.out.printf(LODGING_NOT_EXIST, home);
        } catch (StudentAlreadyExistsException e){
            System.out.printf(STUDENT_ALREADY_EXISTS, e.getStudentRealName());
        } catch (ServiceIsFullException e){
            System.out.printf(LODGING_FULL, home);
        }
    }

    private static void leave(Scanner in, Homeway app){
        String name = in.nextLine().strip();
        try {
            String studentName = app.leave(name);
            System.out.printf(HAS_LEFT, studentName);
        } catch (StudentNotFound e) {
            System.out.printf(NAME_NOT_EXIST, name);
        }
    }

    private static void students(Scanner in, Homeway app){
        String country = in.nextLine().strip();
        Iterator<Student> it = app.students(country);
        if(country.equals("all")){
            if(!it.hasNext()) System.out.println(NO_STUDENTS);
        } else {
            if(!it.hasNext()){
                System.out.printf(NO_STUDENTS_FROM, country);
            }
        }
        while(it.hasNext()){
            StudentGetter student = it.next();
            System.out.printf(LIST_STUDENTS, student.getName(), student.getType().getValue(), student.getLocation().getName());
        }
    }

    private static void go(Scanner in, Homeway app){
        String studentName = in.nextLine().strip();
        String serviceName = in.nextLine();
        try {
            GoRecord record = app.go(studentName, serviceName);
            StudentGetter student = record.student();
            ServiceGetter service = student.getLocation();
            if(record.isDistracted()){
                System.out.printf(IS_NOW_AT, student.getName(), serviceName);
                System.out.printf(IS_DISTRACTED, student.getName());
            } else System.out.printf(IS_NOW_AT + "\n", student.getName(), service.getName());

        } catch (UnknownServiceException e) {
            System.out.printf(UNKNOWN_LOCATION, serviceName);
        } catch (StudentNotFound e) {
            System.out.printf(NAME_NOT_EXIST, studentName);
        } catch (InvalidServiceException e) {
            System.out.printf(INVALID_SERVICE, e.getServiceRealName());
        } catch (StudentAlreadyAtServiceException e) {
            System.out.println(STUDENT_ALREADY_THERE);
        } catch (ServiceIsFullException e) {
            System.out.printf(EATING_FULL, ServiceType.EATING.getValue(), e.getServiceRealName());
        }
    }


    private static void move(Scanner in, Homeway app){
        String studentName = in.nextLine().strip();
        String newHome = in.nextLine();
        try {
            StudentGetter student = app.move(studentName, newHome);
            String serviceName = student.getHome().getName();
            String studentRealName = student.getName();
            System.out.printf(IS_NOW_HOME, serviceName, studentRealName, studentRealName);
        } catch (LodgingNotFound e) {
            System.out.printf(LODGING_NOT_EXIST, newHome);
        } catch (StudentNotFound e) {
            System.out.printf(STUDENT_NOT_EXIST, studentName);
        } catch (ServiceIsFullException e) {
            System.out.printf(LODGING_FULL, newHome);
        } catch (MoveNotAcceptableException e) {
            System.out.printf(MOVE_NOT_ACCEPTED, studentName);
        } catch (StudentAlreadyAtServiceException e) {
            System.out.printf(THAT_IS_HOME, e.getStudentRealName());
        }
    }

    private static void users(Scanner in, Homeway app){
        String order = in.next().strip();
        String serviceName = in.nextLine().strip();
        if (!order.equals("<") && !order.equals(">"))
            System.out.println(INVALID_ORDER);
        try {
            UsersRecord record = app.users(serviceName);
            TwoWayIterator<Student> it = record.iterator();
            if(!it.hasNext()){
                System.out.printf(NO_STUDENTS_ON, record.serviceName());
                return;
            }
            if (order.equals(">")) {
                while (it.hasNext()) {
                    StudentGetter student = it.next();
                    System.out.printf(USERS, student.getName(), student.getType().getValue());
                }
            }
            else if (order.equals("<")) {
                it.fullForward();
                while (it.hasPrevious()) {
                    StudentGetter student = it.previous();
                    System.out.printf(USERS, student.getName(), student.getType().getValue());
                }
            }
        } catch (UnknownServiceException e) {
            System.out.printf(SERVICE_NOT_EXIST, serviceName);
        } catch (ServiceDoesNotControl e) {
            System.out.printf(SERVICES_NOT_CONTROL, e.getServiceRealName());
        }
    }

    private static void where(Scanner in, Homeway app){
        String studentName = in.nextLine().strip();
        try {
            StudentGetter student = app.where(studentName);
            ServiceGetter service = student.getLocation();
            System.out.printf(STUDENT_AT, student.getName(), service.getName(), service.getType().getValue(), service.getLoc()[0], service.getLoc()[1]);
        } catch (StudentNotFound e) {
            System.out.printf(NAME_NOT_EXIST, studentName);
        }
    }

    private static void visited(Scanner in, Homeway app){
        String studentName = in.nextLine().strip();
        try {
            Iterator<Service> it = app.visited(studentName);
            while(it.hasNext()){
                System.out.printf(LIST_VISITED, it.next().getName());
            }
        } catch (StudentNotFound e){
            System.out.printf(NAME_NOT_EXIST, studentName);
        } catch (IsThriftyStudentException e){
            System.out.printf(IS_THRIFTY, e.getStudentRealName());
        } catch (NoServicesException e){
            System.out.printf(NO_SERVICES_VISITED, e.getStudentRealName());
        }
    }

    private static void star(Scanner in, Homeway app){
        int score = in.nextInt();
        String serviceName = in.nextLine().strip();
        String description = in.nextLine();
        if (score < 1 || score > 5){
            System.out.println(INVALID_EVALUATION);
            return;
        }
        try {
            app.star(serviceName, score, description.toLowerCase());
            System.out.println(SERVICE_EVALUATED);
        } catch (InvalidServiceException e) {
            System.out.printf(SERVICE_NOT_EXIST, serviceName);
        }
    }

    private static void ranking(Homeway app){
        Iterator<Service> it = app.ranking();
        if(!it.hasNext()){
            System.out.println(NO_SERVICES);
            return;
        }
        System.out.println(LIST_RANKING);
        while(it.hasNext()){
            Service service = it.next();
            System.out.printf("%s: %d\n", service.getName(), service.getAverageEval());
        }

    }

    private static void ranked(Scanner in, Homeway app){
        String serviceType = in.next();
        int avgEval = in.nextInt();
        String studentName = in.nextLine().strip();
        try {
            Iterator<Service> it = app.ranked(studentName, serviceType, avgEval);
            System.out.printf(LIST_RANKED, serviceType, avgEval);
            while(it.hasNext()){
                Service service = it.next();
                System.out.printf("%s\n",  service.getName());
            }
        } catch (InvalidStars e){
            System.out.println(INVALID_STARS);
        } catch (StudentNotFound e){
            System.out.printf(STUDENT_NOT_EXIST, studentName);
        } catch (InvalidServiceType e){
            System.out.println(INVALID_SERVICE_TYPE);
        } catch (NoServicesOfType e){
            System.out.printf(NO_SERVICES_OF_TYPE, serviceType);
        } catch (NoServicesException e){
            System.out.printf(NO_SERVICES_WITH_AVG, serviceType);
        }
    }

    private static void tag(Scanner in, Homeway app){
        String tag = in.nextLine().strip();
        Iterator<Service> it = app.tag(tag);
        if(!it.hasNext()){
            System.out.printf(NO_TAGGED_SERVICES);
            return;
        }
        while(it.hasNext()){
            Service service = it.next();
            System.out.printf(LIST_TAGGED, service.getType().getValue(), service.getName());
        }
    }

    private static void find(Scanner in, Homeway app){
        String studentName = in.nextLine().strip();
        String serviceType = in.nextLine();
        try {
            ServiceGetter service = app.find(studentName, serviceType);
            System.out.printf(FIND, service.getName());
        } catch (InvalidServiceType e){
            System.out.println(INVALID_SERVICE_TYPE);
        } catch (StudentNotFound e){
            System.out.printf(STUDENT_NOT_EXIST, studentName);
        } catch (NoServicesOfType e){
            System.out.printf(NO_SERVICES_OF_TYPE, serviceType);
        }
    }
}
