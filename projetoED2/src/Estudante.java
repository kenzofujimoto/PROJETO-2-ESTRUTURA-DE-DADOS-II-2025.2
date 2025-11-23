public class Estudante implements Comparable<Estudante>{

    private int id;
    private String name;
    private int hoursStudied;
    private int attendance;
    private String parentalInvolvement;
    private String accessToResources;
    private String extracurricularActivities;
    private int sleepHours;
    private int previousScores;
    private String motivationLevel;
    private String internetAccess;
    private int tutoringSessions;
    private String familyIncome;
    private String teacherQuality;
    private String schoolType;
    private String peerInfluence;
    private int physicalActivity;
    private String learningDisabilities;
    private String parentalEducationLevel;
    private String distanceFromHome;
    private String gender;
    private int examScore;


    public Estudante(int id, String name, int hoursStudied, int attendance,
                     String parentalInvolvement, String accessToResources,
                     String extracurricularActivities, int sleepHours, int previousScores,
                     String motivationLevel, String internetAccess, int tutoringSessions,
                     String familyIncome, String teacherQuality, String schoolType,
                     String peerInfluence, int physicalActivity, String learningDisabilities,
                     String parentalEducationLevel, String distanceFromHome, String gender,
                     int examScore) 
    {
        this.id = id;
        this.name = name;
        this.hoursStudied = hoursStudied;
        this.attendance = attendance;
        this.parentalInvolvement = parentalInvolvement;
        this.accessToResources = accessToResources;
        this.extracurricularActivities = extracurricularActivities;
        this.sleepHours = sleepHours;
        this.previousScores = previousScores;
        this.motivationLevel = motivationLevel;
        this.internetAccess = internetAccess;
        this.tutoringSessions = tutoringSessions;
        this.familyIncome = familyIncome;
        this.teacherQuality = teacherQuality;
        this.schoolType = schoolType;
        this.peerInfluence = peerInfluence;
        this.physicalActivity = physicalActivity;
        this.learningDisabilities = learningDisabilities;
        this.parentalEducationLevel = parentalEducationLevel;
        this.distanceFromHome = distanceFromHome;
        this.gender = gender;
        this.examScore = examScore;
    }

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public int getHoursStudied() { return hoursStudied; }
    public void setHoursStudied(int hoursStudied) { this.hoursStudied = hoursStudied; }

    public int getAttendance() { return attendance; }
    public void setAttendance(int attendance) { this.attendance = attendance; }

    public String getParentalInvolvement() { return parentalInvolvement; }
    public void setParentalInvolvement(String parentalInvolvement) { this.parentalInvolvement = parentalInvolvement; }

    public String getAccessToResources() { return accessToResources; }
    public void setAccessToResources(String accessToResources) { this.accessToResources = accessToResources; }

    public String getExtracurricularActivities() { return extracurricularActivities; }
    public void setExtracurricularActivities(String extracurricularActivities) { this.extracurricularActivities = extracurricularActivities; }

    public int getSleepHours() { return sleepHours; }
    public void setSleepHours(int sleepHours) { this.sleepHours = sleepHours; }

    public int getPreviousScores() { return previousScores; }
    public void setPreviousScores(int previousScores) { this.previousScores = previousScores; }

    public String getMotivationLevel() { return motivationLevel; }
    public void setMotivationLevel(String motivationLevel) { this.motivationLevel = motivationLevel; }

    public String getInternetAccess() { return internetAccess; }
    public void setInternetAccess(String internetAccess) { this.internetAccess = internetAccess; }

    public int getTutoringSessions() { return tutoringSessions; }
    public void setTutoringSessions(int tutoringSessions) { this.tutoringSessions = tutoringSessions; }

    public String getFamilyIncome() { return familyIncome; }
    public void setFamilyIncome(String familyIncome) { this.familyIncome = familyIncome; }

    public String getTeacherQuality() { return teacherQuality; }
    public void setTeacherQuality(String teacherQuality) { this.teacherQuality = teacherQuality; }

    public String getSchoolType() { return schoolType; }
    public void setSchoolType(String schoolType) { this.schoolType = schoolType; }

    public String getPeerInfluence() { return peerInfluence; }
    public void setPeerInfluence(String peerInfluence) { this.peerInfluence = peerInfluence; }

    public int getPhysicalActivity() { return physicalActivity; }
    public void setPhysicalActivity(int physicalActivity) { this.physicalActivity = physicalActivity; }

    public String getLearningDisabilities() { return learningDisabilities; }
    public void setLearningDisabilities(String learningDisabilities) { this.learningDisabilities = learningDisabilities; }

    public String getParentalEducationLevel() { return parentalEducationLevel; }
    public void setParentalEducationLevel(String parentalEducationLevel) { this.parentalEducationLevel = parentalEducationLevel; }

    public String getDistanceFromHome() { return distanceFromHome; }
    public void setDistanceFromHome(String distanceFromHome) { this.distanceFromHome = distanceFromHome; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public int getExamScore() { return examScore; }
    public void setExamScore(int examScore) { this.examScore = examScore; }

    @Override
    public String toString() 
    {
        /* 
        return "Estudante {" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", hoursStudied=" + hoursStudied +
                ", attendance=" + attendance +
                ", parentalInvolvement='" + parentalInvolvement + '\'' +
                ", accessToResources='" + accessToResources + '\'' +
                ", extracurricularActivities='" + extracurricularActivities + '\'' +
                ", sleepHours=" + sleepHours +
                ", previousScores=" + previousScores +
                ", motivationLevel='" + motivationLevel + '\'' +
                ", internetAccess='" + internetAccess + '\'' +
                ", tutoringSessions=" + tutoringSessions +
                ", familyIncome='" + familyIncome + '\'' +
                ", teacherQuality='" + teacherQuality + '\'' +
                ", schoolType='" + schoolType + '\'' +
                ", peerInfluence='" + peerInfluence + '\'' +
                ", physicalActivity=" + physicalActivity +
                ", learningDisabilities='" + learningDisabilities + '\'' +
                ", parentalEducationLevel='" + parentalEducationLevel + '\'' +
                ", distanceFromHome='" + distanceFromHome + '\'' +
                ", gender='" + gender + '\'' +
                ", examScore=" + examScore +
                '}';
                */
        return name;
    }

    @Override
    public int compareTo(Estudante outro) 
    {
        //return name.compareTo(outro.getName());
        return Integer.compare(this.id, outro.getId());
    }
}
