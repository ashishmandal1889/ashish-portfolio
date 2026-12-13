import { useEffect, useState } from "react";
import { apiUrl } from "../config/api";

const defaultExperiences = [
  {
    id: "exp-amaanitvam",
    company: "Amaanitvam Foundation",
    role: "Full-Stack Developer Intern",
    period: "Nov 2026 – Ongoing",
    location: "Remote",
    lede: "Contributing to the official monorepo digital ecosystem powering the public NGO website, administrative portal, team dashboard, learning management system, and modular backend APIs.",
    responsibilities: [
      "Collaborating on React and Vite frontend applications across the monorepo workspace.",
      "Working with Node.js, Express.js, MongoDB, and Firebase Authentication role-based access workflows.",
      "Contributing features, fixes, and enhancements through GitHub pull requests in a remote team environment.",
    ],
    technologies: ["React", "Vite", "Node.js", "Express.js", "MongoDB", "Firebase Auth", "Git"],
  },
  {
    id: "exp-thiranex",
    company: "Thiranex",
    role: "Full Stack Development Intern",
    period: "Oct 2026 – Nov 2026",
    location: "Bengaluru, India",
    lede: "Developed full-stack web applications, integrating responsive interfaces with backend services and RESTful APIs.",
    responsibilities: [
      "Worked on full-stack development tasks and client-facing interfaces.",
      "Developed personal portfolio website and modular application components.",
      "Collaborated on frontend engineering, backend integrations, and version control workflows.",
    ],
    technologies: ["React", "JavaScript", "REST APIs", "CSS3", "Git"],
  },
  {
    id: "exp-code-unnati",
    company: "Code Unnati – SAP & Edunet Foundation",
    role: "Machine Learning Engineer Trainee",
    period: "Aug 10, 2026 – Ongoing",
    location: "Bengaluru, India",
    lede: "Undertaking Machine Learning Engineer training through the Code Unnati programme by SAP and Edunet Foundation, focusing on Python, Machine Learning, and practical data analysis.",
    responsibilities: [
      "Developing foundational and applied knowledge of Python programming for data science.",
      "Learning core Machine Learning and Artificial Intelligence concepts and model workflows.",
      "Exploring data analysis techniques and hands-on practical implementation activities.",
    ],
    technologies: ["Python", "Machine Learning", "Artificial Intelligence", "Data Analysis"],
  },
  {
    id: "exp-aws-infra",
    company: "AWS Cloud Infrastructure & Monitoring Automation",
    role: "Cloud Infrastructure Architect",
    period: "Feb 2026 – Mar 2026",
    location: "Bengaluru, India",
    lede: "Configured secure and resilient cloud infrastructure on AWS, establishing automated monitoring, alerts, and log archiving.",
    responsibilities: [
      "Configured AWS VPC, EC2 instance environments, and S3 secure storage buckets.",
      "Implemented continuous system monitoring and automated alerts using CloudWatch and SNS.",
      "Automated log archiving and backup routines using Bash, cron schedules, and Python scripts.",
    ],
    technologies: ["AWS", "EC2", "VPC", "S3", "CloudWatch", "SNS", "Linux", "Python", "Bash"],
  },
];

const MONTHS = ["Jan", "Feb", "Mar", "Apr", "May", "Jun", "Jul", "Aug", "Sep", "Oct", "Nov", "Dec"];

function formatDateLabel(dateValue, isEnd = false) {
  if (!dateValue) return "";
  const parts = String(dateValue).split("-").map(Number);
  if (parts.length !== 3 || parts.some(Number.isNaN)) return String(dateValue);

  const [year, month, day] = parts;
  const monthName = MONTHS[month - 1];
  if (!monthName) return String(dateValue);

  if (day === 1 || (isEnd && day >= 28)) {
    return `${monthName} ${year}`;
  }
  return `${monthName} ${day}, ${year}`;
}

export default function Experience() {
  const [experiences, setExperiences] = useState(defaultExperiences);
  const [activeExpId, setActiveExpId] = useState(defaultExperiences[0].id);

  useEffect(() => {
    fetch(apiUrl("/api/experiences"))
      .then((res) => {
        if (!res.ok) throw new Error("Failed to load experiences");
        return res.json();
      })
      .then((data) => {
        if (Array.isArray(data) && data.length > 0) {
          const sorted = [...data].sort((a, b) => {
            const dateA = a.startDate || "";
            const dateB = b.startDate || "";
            return dateB.localeCompare(dateA);
          });

          const mapped = sorted.map((item, idx) => {
            const companyName = (item.company || "Engineering Role").replace(/â€“/g, "–");
            const fallback = defaultExperiences.find(
              (d) => d.company.toLowerCase() === companyName.toLowerCase()
            );

            const lines = (item.description || "")
              .split("\n")
              .map((l) => l.trim())
              .filter(Boolean);

            const startStr = formatDateLabel(item.startDate, false);
            const endStr = item.current ? "Ongoing" : formatDateLabel(item.endDate, true);
            const periodStr =
              startStr && endStr ? `${startStr} – ${endStr}` : startStr || endStr || "Recent";

            const techs = (item.technologies || "")
              .split(",")
              .map((t) => t.trim())
              .filter(Boolean);

            return {
              id: item.id ? String(item.id) : `exp-api-${idx}`,
              company: companyName,
              role: item.position || fallback?.role || "Developer",
              period: periodStr,
              location: item.location || fallback?.location || "India",
              lede: lines[0] || fallback?.lede || "Software development and engineering responsibilities.",
              responsibilities: lines.slice(1).length > 0 ? lines.slice(1) : lines,
              technologies: techs.length > 0 ? techs : fallback?.technologies || ["Full-Stack", "Git"],
            };
          });

          setExperiences(mapped);
          setActiveExpId(mapped[0]?.id || "");
        }
      })
      .catch((err) => {
        console.warn("Using default experiences:", err.message);
      });
  }, []);

  return (
    <section id="experience" className="section experience">
      <div className="wrap xp__grid">
        <aside className="xp__index">
          <div className="section__head" style={{ marginBottom: 0 }}>
            <p className="eyebrow">04 / EXPERIENCE</p>
            <h2>Where I've been</h2>
          </div>

          <ol className="xp__list" aria-label="Roles">
            {experiences.map((exp) => {
              const isActive = activeExpId === exp.id;
              return (
                <li key={exp.id}>
                  <button
                    type="button"
                    className="xp__item"
                    data-on={isActive ? "1" : "0"}
                    onClick={() => {
                      setActiveExpId(exp.id);
                      const el = document.getElementById(`job-${exp.id}`);
                      if (el) el.scrollIntoView({ behavior: "smooth", block: "center" });
                    }}
                  >
                    <span className="xp__bullet" aria-hidden="true" />
                    <span className="xp__item-text">
                      <b>{exp.company}</b>
                      <span>{exp.role} · {exp.period}</span>
                    </span>
                  </button>
                </li>
              );
            })}
          </ol>
        </aside>

        <div className="xp__detail">
          {experiences.map((exp) => (
            <article
              key={exp.id}
              className="job"
              id={`job-${exp.id}`}
              data-active={activeExpId === exp.id ? "true" : undefined}
            >
              <p className="job__when">
                <b>{exp.period}</b>
                <span>{exp.location}</span>
              </p>

              <h3>
                {exp.role} <span className="job__at">— {exp.company}</span>
              </h3>

              <div className="job__body">
                <p className="job__lede">{exp.lede}</p>

                <ul className="job__points">
                  {exp.responsibilities.map((resp, i) => (
                    <li key={i}>{resp}</li>
                  ))}
                </ul>

                <div className="s-chips">
                  {exp.technologies.map((t) => (
                    <span key={t} className="s-chip">
                      {t}
                    </span>
                  ))}
                </div>
              </div>
            </article>
          ))}
        </div>
      </div>
    </section>
  );
}
