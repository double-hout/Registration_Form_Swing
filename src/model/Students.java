package model;

public class Students {
    private String id, name, gender, dob, phone, email, province, marital, major, yearLevel,
            payment, shift, photoPath;

    public Students(){}

    // full constructor including payment, shift, photoPath
    public Students(String id, String name, String gender, String dob, String phone, String email,
                     String province, String marital, String major, String year,
                     String payment, String shift, String photoPath){
        this.id = id;
        this.name = name;
        this.gender = gender;
        this.dob = dob;
        this.phone = phone;
        this.email = email;
        this.province = province;
        this.marital = marital;
        this.major = major;
        this.yearLevel = year;
        this.payment = payment;
        this.shift = shift;
        this.photoPath = photoPath;
    }

    //setter
    public void setId(String id){ this.id = id;}
    public void setName(String name){ this.name = name;}
    public void setGender(String g){ this.gender = g;}
    public void setDOB(String d){ this.dob = d;}
    public void setPhone(String p){ this.phone = p;}
    public void setEmail(String e){ this.email = e;}
    public void setProvince(String pro){ this.province = pro;}
    public void setMarital(String m){ this.marital = m;}
    public void setMajor(String ma){ this.major = ma;} // FIX: was writing into marital before
    public void setYearLevel(String y){ this.yearLevel = y;}
    public void setPayment(String p){ this.payment = p;}
    public void setShift(String sh){ this.shift = sh;}
    public void setPhotoPath(String path){ this.photoPath = path;}

    //getter
    public String getId(){ return id;}
    public String getName(){ return name;}
    public String getGender(){ return gender;}
    public String getDOB(){ return dob;}
    public String getPhone(){ return phone;}
    public String getEmail(){ return email;}
    public String getProvince(){ return province;}
    public String getMarital(){ return marital;}
    public String getMajor(){ return major;}
    public String getYearLevel(){ return yearLevel;}
    public String getPayment(){ return payment;}
    public String getShift(){ return shift;}
    public String getPhotoPath(){ return photoPath;}

    // major and province choice
    public static final String [] MAJOR = {"Business Administration","Management","Marketing",
            "Human Resource Management","Accounting","Finance","Banking","Economics",
            "Development Economics","Information Technology","Computer Science","Software Engineering",
            "Civil Engineering","Electrical Engineering", "Telecommunications Engineering","Medicine",
            "Pharmacy","Nursing","Hospitality Management","Tourism Management","Law","International Relations"
        };
    public static final String [] PROVINCE  ={"Banteay Meanchey","Battambang","Kampong Cham","Kampong Chhnang",
            "Kampong Speu","Kampong Thom","Kampot","Kandal","Kep", "Koh Kong","Kratie","Mondulkiri",
            "Oddar Meanchey","Pailin","Phnom Penh","Preah Sihanouk","Preah Vihear","Prey Veng","Pursat",
            "Ratanakiri","Siem Reap","Stung Treng","Svay Rieng","Takeo","Tbong Khmum"
        };

    // where uploaded photos get copied to on disk (photoPath column only stores the file name)
    public static final String FOLDER_PHOTO_PATH = "C:/NetBeanJava/ASS_Y2_T2/student_photos/";
}