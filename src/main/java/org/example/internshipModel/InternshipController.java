package org.example.internshipModel;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/internships")
@CrossOrigin(origins = "*")
public class InternshipController {

    private final InternshipService internshipService;

    public InternshipController(InternshipService internshipService) {
        this.internshipService = internshipService;
    }

    // POST /api/internships?orgId=1
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Internship create(@RequestParam Long orgId, @RequestBody Internship internship) {
        return internshipService.create(orgId, internship);
    }

    // GET /api/internships?field=TECHNOLOGY&maxDuration=6&location=abuja&skills=react,java
    @GetMapping
    public List<Internship> search(@RequestParam(required = false) InternshipField field,
                                   @RequestParam(required = false) Integer maxDuration,
                                   @RequestParam(required = false) String location,
                                   @RequestParam(required = false) String skills) {
        return internshipService.search(field, maxDuration, location, skills);
    }

    // GET /api/internships/fields -> list for dropdowns
    @GetMapping("/fields")
    public List<Map<String, String>> fields() {
        List<Map<String, String>> result = new ArrayList<>();
        for (InternshipField f : InternshipField.values()) {
            result.add(Map.of("value", f.name(), "label", f.getLabel()));
        }
        return result;
    }

    @GetMapping("/{id}")
    public Internship get(@PathVariable Long id) {
        return internshipService.get(id);
    }

    // all listings by one organization (open and closed)
    @GetMapping("/organization/{orgId}")
    public List<Internship> byOrganization(@PathVariable Long orgId) {
        return internshipService.getByOrganization(orgId);
    }

    @PatchMapping("/{id}/close")
    public Internship close(@PathVariable Long id) {
        return internshipService.close(id);
    }
}