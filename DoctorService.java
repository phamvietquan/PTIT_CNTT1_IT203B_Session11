package b5;

import java.util.List;

public class DoctorService {
    private DoctorDAO dao = new DoctorDAO();

    public void showAll() {
        List<Doctor> list = dao.getAllDoctors();
        for (Doctor d : list) {
            System.out.println(d.getId() + " | " + d.getName() + " | " + d.getSpecialty());
        }
    }

    public void addDoctor(String id, String name, String specialty) {
        if (id.isEmpty() || name.isEmpty() || specialty.isEmpty()) {
            System.out.println(" Không được để trống!");
            return;
        }

        if (specialty.length() > 100) {
            System.out.println(" Chuyên khoa quá dài!");
            return;
        }

        Doctor d = new Doctor(id, name, specialty);
        if (dao.addDoctor(d)) {
            System.out.println(" Thêm thành công!");
        }
    }

    public void statistic() {
        dao.countBySpecialty();
    }
}