package com.example.lab1.database;

public class StudentDatabase extends SQLiteOpenHelper {

    private static final String DB_NAME = "StudentDB";
    private static final int DB_VERSION = 1;

    public StudentDatabase(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String sql = "CREATE TABLE student (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT," +
                "name TEXT," +
                "email TEXT)";
        db.execSQL(sql);

        // Insert sẵn 10 sinh viên
        for (int i = 1; i <= 10; i++) {
            db.execSQL("INSERT INTO student(name, email) VALUES('Student " + i + "', 'student"+i+"@gmail.com')");
        }
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS student");
        onCreate(db);
    }

    // CREATE
    public void addStudent(Student s) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", s.getName());
        cv.put("email", s.getEmail());
        db.insert("student", null, cv);
    }

    // READ
    public List<Student> getAllStudents() {
        List<Student> list = new ArrayList<>();
        SQLiteDatabase db = getReadableDatabase();
        Cursor c = db.rawQuery("SELECT * FROM student", null);

        while (c.moveToNext()) {
            list.add(new Student(
                    c.getInt(0),
                    c.getString(1),
                    c.getString(2)
            ));
        }
        c.close();
        return list;
    }

    // UPDATE
    public void updateStudent(Student s) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("name", s.getName());
        cv.put("email", s.getEmail());
        db.update("student", cv, "id=?", new String[]{String.valueOf(s.getId())});
    }

    // DELETE
    public void deleteStudent(int id) {
        SQLiteDatabase db = getWritableDatabase();
        db.delete("student", "id=?", new String[]{String.valueOf(id)});
    }
}

