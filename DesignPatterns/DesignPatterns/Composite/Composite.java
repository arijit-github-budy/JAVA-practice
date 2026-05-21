package DesignPatterns.Composite;

import java.util.ArrayList;
import java.util.List;

// Component interface
interface AccessComponent {
    void showPermission(String indent);
}

// leaf class (individual permission)
class Permission implements AccessComponent {
    private String name;

    Permission(String name) {
        this.name = name;
    }

    @Override
    public void showPermission(String indent) {
        System.out.println(indent + "Permission: " + name);
    }
}

// Composite class (Roles/Groups)
class Role implements AccessComponent {
    private String roleName;
    private List<AccessComponent> permissions = new ArrayList<>();

    Role(String name) {
        this.roleName = name;
    }

    public void add(AccessComponent component) {
        permissions.add(component);
    }

    @Override
    public void showPermission(String indent) {
        System.out.println(indent + "[Role: " + roleName + "]");
        for (AccessComponent component : permissions) {
            component.showPermission(indent);
        }
    }
}

// client
public class Composite {
    public static void main(String[] args) {
        // Define some permissions
        AccessComponent read = new Permission("READ");
        AccessComponent write = new Permission("WRITE");
        AccessComponent deactivate = new Permission("DEACTIVATE");
        AccessComponent delete = new Permission("DELETE");
        AccessComponent reactivate = new Permission("REACTIVATE");
        AccessComponent moderate = new Permission("MODERATE");

        // Guest role
        Role guestRole = new Role("GUEST");
        guestRole.add(read);

        // Client role
        Role clientRole = new Role("CLIENT");
        clientRole.add(read);
        clientRole.add(moderate);

        // Admin role
        Role adminRole = new Role("ADMIN");
        adminRole.add(read);
        adminRole.add(write);
        adminRole.add(deactivate);

        // Superadmin role
        Role superAdminRole = new Role("SUPER_ADMIN");
        superAdminRole.add(adminRole);
        superAdminRole.add(delete);
        superAdminRole.add(reactivate);

        superAdminRole.showPermission(" ");
    }
}
