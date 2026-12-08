package blood_bank;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller
public class PageController {

    private String page(String title, String content) {
        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1">
                <meta name="theme-color" content="#f8f6f3">
                <title>LifeDrop | %s</title>
                <link rel="stylesheet" href="/css/lifedrop.css">
            </head>
            <body>
                <header class="site-header">
                    <div class="topbar">
                        <a class="logo" href="/"><span class="logo-mark" aria-hidden="true">♥</span><span>Life<span class="logo-light">Drop</span></span></a>
                        <nav class="nav-links" aria-label="Main navigation">
                            <a class="nav-link" href="/">Home</a>
                            <a class="nav-link" href="/register">Become a donor</a>
                            <a class="nav-link" href="/donors">Find donors</a>
                            <a class="nav-link" href="/blood-groups">Blood groups</a>
                            <a class="nav-link" href="/blood-stock">Blood stock</a>
                            <a class="nav-link" href="/dashboard">Dashboard</a>
                            <a class="nav-link" href="/about">About</a>
                            <a class="nav-link" href="/contact">Contact</a>
                        </nav>
                    </div>
                </header>
                <main class="page-main">
                    %s
                </main>
                <footer class="site-footer page-footer">
                    <p>LifeDrop · Every drop connects lives.</p>
                </footer>
            </body>
            </html>
            """.formatted(title, content);
    }

    @GetMapping("/blood-groups")
    @ResponseBody
    public String bloodGroups() {
        return page("Blood Groups", """
            <p class="section-kicker">UNDERSTANDING BLOOD</p>
            <h1>Explore blood groups.</h1>
            <p class="subtitle">Select a group to search the donor directory. Compatibility should always be confirmed by qualified medical professionals.</p>

            <div class="blood-grid">
                <a class="blood-card" href="/donors?bloodGroup=A%2B">A+</a>
                <a class="blood-card" href="/donors?bloodGroup=A-">A−</a>
                <a class="blood-card" href="/donors?bloodGroup=B%2B">B+</a>
                <a class="blood-card" href="/donors?bloodGroup=B-">B−</a>
                <a class="blood-card" href="/donors?bloodGroup=AB%2B">AB+</a>
                <a class="blood-card" href="/donors?bloodGroup=AB-">AB−</a>
                <a class="blood-card" href="/donors?bloodGroup=O%2B">O+</a>
                <a class="blood-card" href="/donors?bloodGroup=O-">O−</a>
            </div>

            <div class="card">
                <h2>Why blood groups matter</h2>
                <p>Blood group compatibility is important for safe transfusions. The appropriate blood component and compatibility must be assessed by qualified medical professionals.</p>
            </div>
            <a class="btn" href="/donors">Find donors <span aria-hidden="true">↗</span></a>
            <a class="btn btn-outline" href="/register">Become a donor</a>
            """);
    }

    @GetMapping("/about")
    @ResponseBody
    public String about() {
        return page("About LifeDrop", """
            <p class="section-kicker">OUR PURPOSE</p>
            <h1>About LifeDrop.</h1>
            <div class="card">
                <h2>A community-powered project</h2>
                <p>LifeDrop is a blood bank management system designed to organize donor information and make donor searches easier.</p>
                <p>The application supports donor registration, searching by blood group or city, and viewing information about blood groups.</p>
            </div>
            <div class="card">
                <h2>Built around connection</h2>
                <p>Our goal is to provide a simple platform that helps organize blood donor information and supports people looking for potential donors.</p>
                <p>Donor listings do not guarantee availability. Always contact a hospital or authorized blood bank for urgent transfusion needs.</p>
            </div>
            <a class="btn" href="/register">Become a donor <span aria-hidden="true">↗</span></a>
            <a class="btn btn-outline" href="/donors">Find donors</a>
            """);
    }

    @GetMapping("/contact")
    @ResponseBody
    public String contact() {
        return page("Contact LifeDrop", """
            <p class="section-kicker">GET IN TOUCH</p>
            <h1>Contact LifeDrop.</h1>
            <p class="subtitle">Have a question about the LifeDrop project? Use the contact information configured by your project administrator.</p>
            <div class="card">
                <h2>Project information</h2>
                <p><strong>Project:</strong> LifeDrop Blood Bank Management System</p>
                <p><strong>Email:</strong> lifedrop@example.com</p>
                <p><strong>Phone:</strong> Add your verified project contact number.</p>
                <p><strong>Location:</strong> Add your project location.</p>
                <p>Replace example details with verified contact information before publishing.</p>
            </div>
            <a class="btn" href="/">Back to home <span aria-hidden="true">↗</span></a>
            """);
    }
}
