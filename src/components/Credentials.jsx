import { useEffect, useState } from "react";
import { apiUrl } from "../config/api";

const defaultEducation = [
  {
    title: "B.E. Computer Science and Engineering",
    institution: "SEA College of Engineering & Technology",
    meta: "CGPA: 7.8/10 · VTU · 2023 – 2027",
  },
];

const defaultPublications = [
  {
    title: "AI-Enabled Online Food Management System for Reducing Food Waste",
    organization: "International Journal of Innovative Research in Technology (IJIRT)",
    meta: "Volume 13, Issue 7, Dec 2026 (pp. 2159–2164) · DOI: 10.64643/IJIRT212312",
    link: "https://doi.org/10.64643/IJIRT212312",
  },
  {
    title: "Smart Waste Monitoring System for Sustainable Smart Cities",
    organization: "International Journal Research Publication Analysis (IJRPA)",
    meta: "Volume 2, Issue 1, Jan 2026 · DOI: 101555/ijrpa.5184",
  },
];

const defaultAchievements = [
  {
    title: "100+ Data Structures & Algorithms Solved",
    organization: "LeetCode",
    meta: "Consistent problem-solving in algorithms and data structures.",
    link: "https://leetcode.com/u/ashishmandal1889/",
  },
  {
    title: "Hackathon Competitions & AI Innovation",
    organization: "Aptos Ctrl+Move, KRNL Dekoded & Hack2Skill",
    meta: "Built MindFlow AI during Hack2Skill; explored AI and Web3 architectures.",
  },
];

const defaultCertifications = [
  {
    title: "Artificial Intelligence Fundamentals",
    organization: "IBM SkillsBuild",
    meta: "Issued Sep 2024",
  },
  {
    title: "Building RAG Apps Using MongoDB",
    organization: "MongoDB",
    meta: "Issued Oct 2026",
  },
  {
    title: "Observability for AI Agents",
    organization: "MongoDB",
    meta: "Issued Oct 2026",
  },
  {
    title: "Data Analytics Essentials",
    organization: "Coursera",
    meta: "Issued Jul 2023",
  },
  {
    title: "Code Unnati Program",
    organization: "SAP and Edunet Foundation",
    meta: "Machine Learning training and applied AI",
  },
];

function CredentialList({ items }) {
  return (
    <ul>
      {items.map((item, idx) => (
        <li key={`${item.title}-${idx}`}>
          {item.link ? (
            <a
              href={item.link}
              target="_blank"
              rel="noopener noreferrer"
              className="cred__link"
            >
              <b>{item.title}</b>
              <span>{item.organization}</span>
              <span className="cred__meta">{item.meta}</span>
            </a>
          ) : (
            <>
              <b>{item.title}</b>
              <span>{item.organization}</span>
              <span className="cred__meta">{item.meta}</span>
            </>
          )}
        </li>
      ))}
    </ul>
  );
}

export default function Credentials() {
  const [education] = useState(defaultEducation);
  const [publications] = useState(defaultPublications);
  const [achievements, setAchievements] = useState(defaultAchievements);
  const [certifications, setCertifications] = useState(defaultCertifications);

  useEffect(() => {
    fetch(apiUrl("/api/credentials"))
      .then((res) => {
        if (!res.ok) throw new Error("Failed to load credentials");
        return res.json();
      })
      .then((data) => {
        if (Array.isArray(data) && data.length > 0) {
          const mergedCerts = [...defaultCertifications];
          data
            .filter((c) => c.type === "CERTIFICATE")
            .forEach((c) => {
              const title = (c.name || c.title || "").trim();
              if (!title) return;
              const exists = mergedCerts.some(
                (existing) => existing.title.toLowerCase() === title.toLowerCase()
              );
              if (!exists) {
                mergedCerts.push({
                  title,
                  organization: c.issuer || c.organization || "",
                  meta: c.issueDate || c.date || "",
                  link: c.url || "",
                });
              }
            });

          const mergedAchs = [...defaultAchievements];
          data
            .filter((c) => c.type === "ACHIEVEMENT")
            .forEach((c) => {
              const title = (c.name || c.title || "").trim();
              if (!title) return;
              const lower = title.toLowerCase();
              const isKnownItem =
                mergedAchs.some((a) => a.title.toLowerCase() === lower) ||
                defaultPublications.some((p) => p.title.toLowerCase() === lower) ||
                lower.includes("100+ dsa") ||
                lower.includes("hackathon") ||
                lower.includes("smart waste monitoring");

              if (!isKnownItem) {
                mergedAchs.push({
                  title,
                  organization: c.issuer || c.organization || "",
                  meta: c.description || c.meta || "",
                  link: c.url || "",
                });
              }
            });

          setCertifications(mergedCerts);
          setAchievements(mergedAchs);
        }
      })
      .catch((err) => {
        console.warn("Using default verified credentials:", err.message);
      });
  }, []);

  return (
    <section id="credentials" className="section credentials">
      <div className="wrap">
        <div className="section__head">
          <p className="eyebrow">05 / BACKGROUND &amp; RECOGNITION</p>
          <h2>Education, publications &amp; credentials</h2>
        </div>

        <div className="creds">
          {/* Column 1: Education & Publications */}
          <div className="cred-stack">
            <div className="cred">
              <h3>Education</h3>
              <ul>
                {education.map((item, idx) => (
                  <li key={idx}>
                    <b>{item.title}</b>
                    <span>{item.institution}</span>
                    <span className="cred__meta">{item.meta}</span>
                  </li>
                ))}
              </ul>
            </div>

            <div className="cred">
              <h3>Publications</h3>
              <CredentialList items={publications} />
            </div>
          </div>

          {/* Column 2: Awards & Achievements */}
          <div className="cred">
            <h3>Awards &amp; Achievements</h3>
            <CredentialList items={achievements} />
          </div>

          {/* Column 3: Certifications */}
          <div className="cred">
            <h3>Certifications</h3>
            <CredentialList items={certifications} />
          </div>
        </div>
      </div>
    </section>
  );
}
