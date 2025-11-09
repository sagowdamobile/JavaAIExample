-- Sample data for task_details
INSERT INTO task_details (task_number, task_name, task_executor_name, task_status, task_notes, created_by, updated_by) VALUES
('TASK-001', 'Implement user authentication', 'John Doe', 'IN_PROGRESS', 'Working on OAuth2 integration', 'admin', 'admin'),
('TASK-002', 'Design database schema', 'Jane Smith', 'COMPLETED', 'Schema approved and deployed', 'admin', 'admin'),
('TASK-003', 'Setup CI/CD pipeline', 'Bob Johnson', 'OPEN', 'Need to configure Jenkins', 'admin', 'admin'),
('TASK-004', 'Write API documentation', 'Alice Brown', 'IN_PROGRESS', 'Using Swagger for docs', 'admin', 'admin'),
('TASK-005', 'Fix login bug', 'John Doe', 'COMPLETED', 'Bug fixed in version 2.1', 'admin', 'admin'),
('TASK-006', 'Optimize database queries', 'Jane Smith', 'OPEN', 'Performance review pending', 'admin', 'admin'),
('TASK-007', 'Implement search feature', 'Bob Johnson', 'IN_PROGRESS', 'Elasticsearch integration', 'admin', 'admin'),
('TASK-008', 'Update dependencies', 'Alice Brown', 'OPEN', 'Security patches needed', 'admin', 'admin'),
('TASK-009', 'Create user dashboard', 'John Doe', 'COMPLETED', 'Dashboard deployed to production', 'admin', 'admin'),
('TASK-010', 'Setup monitoring', 'Jane Smith', 'OPEN', 'Evaluating Prometheus', 'admin', 'admin');

-- Sample data for task_history
INSERT INTO task_history (task_id, task_number, action, action_by, old_status, new_status, notes) VALUES
(1, 'TASK-001', 'Status Changed', 'John Doe', 'OPEN', 'IN_PROGRESS', 'Started working on authentication'),
(2, 'TASK-002', 'Status Changed', 'Jane Smith', 'OPEN', 'IN_PROGRESS', 'Started database design'),
(2, 'TASK-002', 'Status Changed', 'Jane Smith', 'IN_PROGRESS', 'COMPLETED', 'Schema finalized and approved'),
(3, 'TASK-003', 'Task Created', 'admin', NULL, 'OPEN', 'New CI/CD task created'),
(4, 'TASK-004', 'Status Changed', 'Alice Brown', 'OPEN', 'IN_PROGRESS', 'Started API documentation'),
(5, 'TASK-005', 'Status Changed', 'John Doe', 'OPEN', 'IN_PROGRESS', 'Investigating login issue'),
(5, 'TASK-005', 'Status Changed', 'John Doe', 'IN_PROGRESS', 'COMPLETED', 'Login bug resolved'),
(6, 'TASK-006', 'Task Created', 'admin', NULL, 'OPEN', 'Database optimization task'),
(7, 'TASK-007', 'Status Changed', 'Bob Johnson', 'OPEN', 'IN_PROGRESS', 'Working on search implementation'),
(8, 'TASK-008', 'Task Created', 'admin', NULL, 'OPEN', 'Dependency update required'),
(9, 'TASK-009', 'Status Changed', 'John Doe', 'OPEN', 'IN_PROGRESS', 'Dashboard development started'),
(9, 'TASK-009', 'Status Changed', 'John Doe', 'IN_PROGRESS', 'COMPLETED', 'Dashboard completed and deployed'),
(10, 'TASK-010', 'Task Created', 'admin', NULL, 'OPEN', 'Monitoring setup needed');
