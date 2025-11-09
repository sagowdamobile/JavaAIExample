-- Schema for task_details table
CREATE TABLE IF NOT EXISTS task_details (
    task_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    task_number VARCHAR(50) NOT NULL UNIQUE,
    task_name VARCHAR(255) NOT NULL,
    task_executor_name VARCHAR(255),
    task_status VARCHAR(50) NOT NULL,
    task_notes TEXT,
    created_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    created_by VARCHAR(255),
    updated_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
    updated_by VARCHAR(255)
);

-- Schema for task_history table
CREATE TABLE IF NOT EXISTS task_history (
    history_id BIGINT AUTO_INCREMENT PRIMARY KEY,
    task_id BIGINT NOT NULL,
    task_number VARCHAR(50) NOT NULL,
    action VARCHAR(100) NOT NULL,
    action_by VARCHAR(255),
    action_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    old_status VARCHAR(50),
    new_status VARCHAR(50),
    notes TEXT,
    FOREIGN KEY (task_id) REFERENCES task_details(task_id)
);

-- Create indexes for better query performance
CREATE INDEX idx_task_status ON task_details(task_status);
CREATE INDEX idx_task_executor ON task_details(task_executor_name);
CREATE INDEX idx_task_number ON task_details(task_number);
CREATE INDEX idx_history_task_id ON task_history(task_id);
CREATE INDEX idx_history_action_date ON task_history(action_date);
