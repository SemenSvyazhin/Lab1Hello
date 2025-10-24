package ru.svyazhin.MyFirstTestAppSpringBoot.task2;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.*;

@RestController
public class Task2Controller {

    private List<String> arrayList;
    private Map<Integer, String> hashMap;
    private int counter = 0;

    // 1. updateArrayList(String s)
    @GetMapping("/update-array")
    public ResponseEntity<String> updateArrayList(@RequestParam String s) {
        if (arrayList == null) arrayList = new ArrayList<>();
        arrayList.add(s);
        return ResponseEntity.ok("Added '" + s + "'; ArrayList size=" + arrayList.size());
    }

    // 2. showArrayList()
    @GetMapping("/show-array")
    public List<String> showArrayList() {
        return arrayList == null ? Collections.emptyList() : arrayList;
    }

    // 3. updateHashMap(String s)
    @GetMapping("/update-map")
    public ResponseEntity<String> updateHashMap(@RequestParam String s) {
        if (hashMap == null) hashMap = new LinkedHashMap<>();
        hashMap.put(++counter, s);
        return ResponseEntity.ok("Added key=" + counter + ", value='" + s + "'");
    }

    // 4. showHashMap()
    @GetMapping("/show-map")
    public Map<Integer, String> showHashMap() {
        return hashMap == null ? Collections.emptyMap() : hashMap;
    }

    // 5. showAllLenght()
    @GetMapping("/show-all-lenght")
    public String showAllLenght() {
        int arrSize = (arrayList == null) ? 0 : arrayList.size();
        int mapSize = (hashMap == null) ? 0 : hashMap.size();
        return "ArrayList size=" + arrSize + ", HashMap size=" + mapSize;
    }
}
