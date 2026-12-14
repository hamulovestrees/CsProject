import util.Util;
import lombok.Getter;

@Getter
public class Department {
    private String departmentId;
    private String departmentName;
    private static int nextId = 1;


    public static boolean isDepartmentNameValid(String departmentName) {
        if (departmentName == null || departmentName.isEmpty()) {
            return false;
        }

        for (int i = 0; i < departmentName.length(); i++) {
            char character = departmentName.charAt(i);
            boolean isLetter = (character >= 'A' && character <= 'Z')
                    || (character >= 'a' && character <= 'z');

            if (!isLetter && character != ' ') {
                return false;
            }
        }

        return true;
    }


    public Department(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentId = String.format("D%02d", nextId);
            nextId++;
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentId = null;
            this.departmentName = null;
        }
    }


    public void setDepartmentName(String departmentName) {
        if (isDepartmentNameValid(departmentName)) {
            this.departmentName = Util.toTitleCase(departmentName);
        } else {
            this.departmentName = null;
        }
    }


    public static int getNextId() {
        return nextId;
    }


    @Override
    public String toString() {
        return departmentId + " - " + departmentName;
    }


    @Override
    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }

        if (!(object instanceof Department)) {
            return false;
        }

        Department department = (Department) object;

        boolean sameId = this.departmentId == department.departmentId
                || (this.departmentId != null && this.departmentId.equals(department.departmentId));
        boolean sameName = this.departmentName == department.departmentName
                || (this.departmentName != null && this.departmentName.equals(department.departmentName));

        return sameId && sameName;
    }
}
