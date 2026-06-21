DROP TABLE IF EXISTS teacher_personal_information;


-- TABLE Definition
CREATE TABLE teacher_personal_information (
  id SERIAL PRIMARY KEY,
  full_name VARCHAR(225) NOT NULL,
  place_of_birth VARCHAR(225),
  date_of_birth DATE,
  related_id NUMERIC NOT NULL UNIQUE,
  basic_skills VARCHAR(225) NOT NULL,
  phone_number VARCHAR,
  nationality VARCHAR(225),
  province VARCHAR(225),
  city VARCHAR(225),
  district VARCHAR(225),
  village VARCHAR(225),
  rt VARCHAR(225),
  rw VARCHAR(225),
  name_of_street VARCHAR(225),
  house_number VARCHAR(225),
  created_at TIMESTAMP NOT NULL DEFAULT now(),
  updated_at TIMESTAMP NOT NULL DEFAULT now(),
  deleted_at TIMESTAMP,
  user_id INTEGER,
  CONSTRAINT fk_user FOREIGN KEY (user_id) REFERENCES users(id) ON DELETE CASCADE
);

-- Indexes
CREATE INDEX idx_teacher_user_id ON teacher_personal_information(user_id);
CREATE INDEX idx_teacher_related_id ON teacher_personal_information(related_id);
CREATE INDEX idx_teacher_not_deleted ON teacher_personal_information(deleted_at);
