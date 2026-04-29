import org.springframework.web.bind.annotation.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*") // للسماح لصفحات HTML بالاتصال بالسيرفر
public class CompetitionController {

    // محاكاة لقاعدة البيانات (في الواقع ستستخدم Repository)
    private static List<Map<String, Object>> students = new ArrayList<>();
    private static Map<String, String> adSettings = new HashMap<>() {{
        put("title", "تنبيه هام للمتسابقين");
        put("content", "أهلاً بكم في مسابقة المسيري");
    }};
    private static String adminPassword = "123456";

    // 1. استقبال طلب تقديم جديد من صفحة المستخدم
    @PostMapping("/user/register")
    public ResponseEntity<?> register(@RequestBody Map<String, Object> studentData) {
        studentData.put("id", (long) (students.size() + 1));
        studentData.put("status", "PENDING");
        studentData.put("privateMessage", "سيتم مراجعة طلبك قريباً");
        students.add(studentData);
        return ResponseEntity.ok("تم استلام طلبك بنجاح ✅");
    }

    // 2. جلب كل الطلاب للأدمن (م. يوسف غريب)
    @GetMapping("/admin/students")
    public List<Map<String, Object>> getAllStudents() {
        return students;
    }

    // 3. قبول الطالب وتوليد حساب له
    @PostMapping("/admin/accept/{id}")
    public ResponseEntity<?> acceptStudent(@PathVariable Long id) {
        for (Map<String, Object> s : students) {
            if (s.get("id").equals(id)) {
                s.put("status", "ACCEPTED");
                s.put("username", "user" + id);
                s.put("password", "pass" + (int)(Math.random()*9000));
                return ResponseEntity.ok(s); // يرجع بيانات الحساب الجديد
            }
        }
        return ResponseEntity.badRequest().body("الطالب غير موجود");
    }

    // 4. إرسال رسالة خاصة للطالب
    @PostMapping("/admin/send-message/{id}")
    public ResponseEntity<?> sendMessage(@PathVariable Long id, @RequestBody String msg) {
        students.stream()
                .filter(s -> s.get("id").equals(id))
                .forEach(s -> s.put("privateMessage", msg));
        return ResponseEntity.ok("تم إرسال الرسالة");
    }

    // 5. حذف طالب نهائياً
    @DeleteMapping("/admin/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable Long id) {
        students.removeIf(s -> s.get("id").equals(id));
        return ResponseEntity.ok("تم الحذف نهائياً");
    }

    // 6. تحديث الإعلان العام للموقع
    @PostMapping("/admin/update-ad")
    public ResponseEntity<?> updateAd(@RequestBody Map<String, String> newAd) {
        adSettings.put("title", newAd.get("title"));
        adSettings.put("content", newAd.get("content"));
        return ResponseEntity.ok("تم تحديث المنصة");
    }

    // 7. تغيير باسورد لوحة الإدارة
    @PostMapping("/admin/change-pass")
    public ResponseEntity<?> changePass(@RequestParam String oldP, @RequestParam String newP) {
        if(adminPassword.equals(oldP)) {
            adminPassword = newP;
            return ResponseEntity.ok("تم تغيير الباسورد بنجاح");
        }
        return ResponseEntity.badRequest().body("الباسورد القديم خطأ");
    }
}
