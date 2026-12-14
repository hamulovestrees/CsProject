# Class diagram

```mermaid
classDiagram
    class Address {
        -streetNo: int
        -street: String
        -city: String
        -province: Province
        -postalCode: String
        +isPostalCodeValid(postalCode: String) boolean$
        +setPostalCode(postalCode: String) void
        +toString() String
        +equals(object: Object) boolean
    }

    class Department {
        -departmentId: String
        -departmentName: String
        -nextId: int$
        +isDepartmentNameValid(departmentName: String) boolean$
        +setDepartmentName(departmentName: String) void
        +toString() String
        +equals(object: Object) boolean
    }

    class Student {
        -studentId: String
        -studentName: String
        -gender: Gender
        -address: Address
        -department: Department
        -registeredCourses: List~Course~
        -nextId: int$
        +registerCourse(course: Course) boolean
        +dropCourse(course: Course) boolean
        +toSimplifiedString() String
        +toString() String
        +equals(object: Object) boolean
    }

    class Assignment {
        -assignmentId: String
        -assignmentName: String
        -weight: double
        -scores: List~Integer~
        -nextId: int$
        +calcAssignmentAvg() double
        +generateRandomScore() void
        +toString() String
    }

    class Course {
        -courseId: String
        -courseName: String
        -credits: double
        -department: Department
        -assignments: List~Assignment~
        -registeredStudents: List~Student~
        -finalScores: List~Integer~
        -nextId: int$
        +isAssignmentWeightValid() boolean
        +registerStudent(student: Student) boolean
        +calcStudentsAverage() int[]
        +addAssignment(assignmentName: String, weight: double) boolean
        +generateScores() void
        +displayScores() void
        +toSimplifiedString() String
        +toString() String
        +equals(object: Object) boolean
    }

    class Util {
        +toTitleCase(str: String) String$
    }

    class Gender {
        <<enumeration>>
        MALE
        FEMALE
    }

    class Province {
        <<enumeration>>
        AB
        BC
        MB
        NB
        NL
        NS
        NT
        NU
        ON
        PE
        QC
        SK
        YT
    }

    Department "1" --> "0..*" Course : offers
    Department "1" --> "0..*" Student : belongs to
    Student "1" o-- "1" Address : lives at
    Course "1" *-- "0..*" Assignment : holds
    Course "0..*" -- "0..*" Student : registered in
    Student ..> Gender
    Address ..> Province
    Course ..> Util : uses
    Student ..> Util : uses
    Department ..> Util : uses
    Assignment ..> Util : uses
```
