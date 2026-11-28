import { jsx as _jsx, jsxs as _jsxs } from "react/jsx-runtime";
import { Users, BarChart3, Calendar, Search, Shield, Zap, BrainCircuit, Globe } from 'lucide-react';
const FEATURES = [
    {
        icon: BrainCircuit,
        title: 'Application Pipeline',
        description: 'Recruiters can review applications and update candidate statuses through the hiring pipeline.',
        color: '#6366f1',
    },
    {
        icon: Search,
        title: 'Job Discovery',
        description: 'Candidates can browse published jobs and review role details before applying.',
        color: '#8b5cf6',
    },
    {
        icon: Calendar,
        title: 'Interview Scheduling',
        description: 'Recruiters can create and review interview schedules for applications.',
        color: '#a78bfa',
    },
    {
        icon: BarChart3,
        title: 'Recruiter Dashboard',
        description: 'Recruiter dashboards summarize job and application activity available in the service.',
        color: '#f59e0b',
    },
    {
        icon: Users,
        title: 'Role-scoped Workflows',
        description: 'Candidate and recruiter actions are scoped to authenticated roles and owned records.',
        color: '#10b981',
    },
    {
        icon: Globe,
        title: 'Recruiter Job Management',
        description: 'Recruiters can create and update job listings; external job-board publishing is not configured.',
        color: '#0284c7',
    },
    {
        icon: Shield,
        title: 'Access Control and Audit',
        description: 'JWT authentication, role checks, verified-account access, and selected service-level audit events are implemented. No independent compliance certification is claimed.',
        color: '#6366f1',
    },
    {
        icon: Zap,
        title: 'Application Lifecycle',
        description: 'Candidates can submit applications and recruiters can update review status; configurable automation rules are not implemented.',
        color: '#8b5cf6',
    },
];
export default function Features() {
    return (_jsx("section", { id: "platform", className: "py-24 lg:py-32", style: { background: 'var(--background)' }, children: _jsxs("div", { className: "max-w-7xl mx-auto px-5 lg:px-8", children: [_jsxs("div", { className: "max-w-xl mb-16", children: [_jsx("div", { className: "text-xs font-mono font-medium tracking-widest mb-4 uppercase", style: { color: 'var(--accent)' }, children: "Platform Capabilities" }), _jsx("h2", { className: "text-3xl lg:text-4xl font-extrabold leading-tight mb-4", style: { color: 'var(--text-primary)', fontFamily: 'Plus Jakarta Sans, sans-serif' }, children: "Built for candidate and recruiter workflows" }), _jsx("p", { className: "text-base leading-relaxed", style: { color: 'var(--text-secondary)' }, children: "Use the included workflows for job discovery, applications, recruiter review, and interview scheduling." })] }), _jsx("div", { className: "grid sm:grid-cols-2 lg:grid-cols-4 gap-5", children: FEATURES.map((f, i) => (_jsxs("div", { className: "group p-5 rounded-2xl border transition-all duration-300 hover:shadow-lg cursor-default", style: {
                            background: 'var(--surface)',
                            borderColor: 'var(--border)',
                            boxShadow: 'var(--card-shadow)',
                            animationDelay: `${i * 50}ms`,
                        }, onMouseEnter: e => {
                            e.currentTarget.style.borderColor = `${f.color}40`;
                            e.currentTarget.style.boxShadow = `var(--card-shadow-hover), 0 0 0 1px ${f.color}20`;
                        }, onMouseLeave: e => {
                            e.currentTarget.style.borderColor = 'var(--border)';
                            e.currentTarget.style.boxShadow = 'var(--card-shadow)';
                        }, children: [_jsx("div", { className: "w-10 h-10 rounded-xl flex items-center justify-center mb-4", style: { background: `${f.color}18`, color: f.color }, children: _jsx(f.icon, { size: 20 }) }), _jsx("h3", { className: "text-sm font-semibold mb-2", style: { color: 'var(--text-primary)', fontFamily: 'Plus Jakarta Sans, sans-serif' }, children: f.title }), _jsx("p", { className: "text-xs leading-relaxed", style: { color: 'var(--text-secondary)' }, children: f.description })] }, f.title))) })] }) }));
}
