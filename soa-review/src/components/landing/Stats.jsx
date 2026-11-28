import { jsx as _jsx, jsxs as _jsxs } from "react/jsx-runtime";
import { TrendingUp, Clock, Star, Building2 } from 'lucide-react';
const STATS = [
    { icon: Building2, value: '4', label: 'Spring Boot Services', sub: 'Gateway, auth, jobs, and applications' },
    { icon: Clock, value: 'Java 21', label: 'Backend Runtime', sub: 'Spring Boot microservices' },
    { icon: TrendingUp, value: 'PostgreSQL', label: 'Persistent Storage', sub: 'Auth and service-owned records' },
    { icon: Star, value: 'JWT', label: 'API Authentication', sub: 'Role and verified-account checks' },
];
const TESTIMONIALS = [
    {
        quote: 'Candidates can browse published jobs and submit applications.',
        author: 'Candidate workflow', role: 'Job discovery', company: 'Application submission',
    },
    {
        quote: 'Recruiters can manage job listings, review applications, and schedule interviews.',
        author: 'Recruiter workflow', role: 'Job management', company: 'Application review',
    },
    {
        quote: 'Protected APIs enforce signed JWT, role, and verified-account checks.',
        author: 'Service architecture', role: 'JWT authorization', company: 'PostgreSQL persistence',
    },
];
export default function Stats() {
    return (_jsx("section", { id: "how-it-works", className: "py-24 lg:py-32", style: { background: 'var(--surface)' }, children: _jsxs("div", { className: "max-w-7xl mx-auto px-5 lg:px-8", children: [_jsx("div", { className: "grid grid-cols-2 lg:grid-cols-4 gap-5 mb-20", children: STATS.map(s => (_jsxs("div", { className: "p-6 rounded-2xl border", style: { background: 'var(--background)', borderColor: 'var(--border)' }, children: [_jsx("div", { className: "w-9 h-9 rounded-xl flex items-center justify-center mb-4", style: { background: 'var(--accent-light)', color: 'var(--accent)' }, children: _jsx(s.icon, { size: 18 }) }), _jsx("div", { className: "text-2xl lg:text-3xl font-extrabold mb-1", style: { color: 'var(--text-primary)', fontFamily: 'Plus Jakarta Sans, sans-serif' }, children: s.value }), _jsx("div", { className: "text-sm font-medium mb-0.5", style: { color: 'var(--text-primary)' }, children: s.label }), _jsx("div", { className: "text-xs", style: { color: 'var(--text-muted)' }, children: s.sub })] }, s.label))) }), _jsx("div", { className: "grid md:grid-cols-3 gap-5", children: TESTIMONIALS.map(t => (_jsxs("div", { className: "p-6 rounded-2xl border", style: { background: 'var(--background)', borderColor: 'var(--border)' }, children: [_jsx("div", { className: "text-2xl mb-4", style: { color: 'var(--accent)' }, children: "PROJECT FACT" }), _jsx("p", { className: "text-sm leading-relaxed mb-5", style: { color: 'var(--text-secondary)' }, children: t.quote }), _jsxs("div", { children: [_jsx("div", { className: "text-sm font-semibold", style: { color: 'var(--text-primary)', fontFamily: 'Plus Jakarta Sans, sans-serif' }, children: t.author }), _jsxs("div", { className: "text-xs mt-0.5", style: { color: 'var(--text-muted)' }, children: [t.role, " \u00B7 ", t.company] })] })] }, t.author))) })] }) }));
}
