/*
 * Applicant class for the form
 * Author: HaileyShukla
 * COMP228 Lab6 Fall 2025
 */
package application;

public class Applicant {

    private int id;
    private String firstName;
    private String lastName;
    private String email;
    private String website;
    private String positionApplied;
    private String salaryReq;
    private String startDate;
    private String phone;
    private String fax;
    private String relocate;
    private String lastCompany;
    private String comments;

    //id
    public int getId() { 
    	return id; 
    }
    public void setId(int id) { 
    	this.id = id; 
    }

    //firstName
    public String getFirstName() { 
    	return firstName; 
    }
    public void setFirstName(String firstName) { 
    	this.firstName = firstName; 
    }

    //lastName
    public String getLastName() { 
    	return lastName; 
    }
    public void setLastName(String lastName) { 
    	this.lastName = lastName; 
    }

    //email
    public String getEmail() { 
    	return email; 
    }
    public void setEmail(String email) { 
    	this.email = email; 
    }

    //website
    public String getWebsite() { 
    	return website; 
    	}
    public void setWebsite(String website) { 
    	this.website = website; 
    }

    //positionApplied
    public String getPositionApplied() { 
    	return positionApplied; 
    }
    public void setPositionApplied(String positionApplied) {
        this.positionApplied = positionApplied;
    }

    //salaryReq
    public String getSalaryReq() {
    	return salaryReq;
    }
    public void setSalaryReq(String salaryReq) { 
    	this.salaryReq = salaryReq; 
    }

    // startDate
    public String getStartDate() {
    	return startDate;
    }
    public void setStartDate(String startDate) { 
    	this.startDate = startDate; 
    }

    //phone
    public String getPhone() {
    	return phone;
    }
    public void setPhone(String phone) { 
    	this.phone = phone; 
    }

    //fax
    public String getFax() { 
    	return fax; 
    }
    public void setFax(String fax) { 
    	this.fax = fax; 
    }

    //relocate
    public String getRelocate() { 
    	return relocate; 
    }
    public void setRelocate(String relocate) { 
    	this.relocate = relocate; 
    }

    //lastCompany
    public String getLastCompany() { 
    	return lastCompany; 
    }
    public void setLastCompany(String lastCompany) {
        this.lastCompany = lastCompany;
    }

    //comments
    public String getComments() { 
    	return comments; 
    	}
    public void setComments(String comments) { 
    	this.comments = comments; 
    }
}
