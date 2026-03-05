package com.projeto_final.controle_de_medicacao.model.User;

public enum UserRole {
    ADMIN("admin"),
    USER("user");

    private String role;

     UserRole(String role) {
         this.role = role;
    }

    public String getRole() {
         return role;
    }

    public String getAuthority() {
        return "ROLE_" + this.name();
    }
}
