package com.airtribe.meditrack.util;
import com.airtribe.meditrack.entity.*;
import java.util.*;
public final class AIHelper {
    private AIHelper() {}
    public static List<Doctor> recommend(String symptom, Collection<Doctor> doctors) {
        String s=symptom.toLowerCase(Locale.ROOT);
        Specialization wanted = s.contains("heart") || s.contains("chest") ? Specialization.CARDIOLOGY :
            s.contains("skin") || s.contains("rash") ? Specialization.DERMATOLOGY :
            s.contains("bone") || s.contains("joint") ? Specialization.ORTHOPEDICS :
            s.contains("head") || s.contains("nerve") ? Specialization.NEUROLOGY : Specialization.GENERAL;
        List<Doctor> result=new ArrayList<Doctor>();
        for (Doctor d: doctors) if (d.getSpecialization()==wanted) result.add(d);
        return result;
    }
}
