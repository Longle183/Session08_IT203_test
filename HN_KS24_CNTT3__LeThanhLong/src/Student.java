public class Student {

    private String id;
    private String name;
    private double score;


    public Student() {
    }

    public Student(String id, String name, double score) {
        this.id = id;
        this.name = name;
        this.score = score;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        if (id.matches("SV\\d{3}")) {
            this.id = id;
        } else {
            System.out.println(" Mã SV không hợp lệ (VD: SV001)");
        }
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        if (score >= 0 && score <= 10) {
            this.score = score;
        } else {
            System.out.println(" Điểm phải từ 0 đến 10");
        }
    }

    public String getRank() {
        if (score >= 8.0) {
            return "Gioi";
        } else if (score >= 6.5) {
            return "Kha";
        } else {
            return "Trung Binh";
        }
    }

    @Override
    public String toString() {
        return String.format(
                "Mã: %s | Tên: %s | Điểm: %.2f | Học lực: %s",
                id, name, score, getRank()
        );
    }
}