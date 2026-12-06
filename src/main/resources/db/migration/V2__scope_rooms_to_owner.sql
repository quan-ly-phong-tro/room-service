ALTER TABLE rooms ADD COLUMN owner_account_id UUID;

-- Existing records are kept and remain outside the authenticated API until assigned.
ALTER TABLE rooms ADD CONSTRAINT rooms_owner_required
    CHECK (owner_account_id IS NOT NULL) NOT VALID;

CREATE INDEX rooms_owner_idx ON rooms (owner_account_id, code, id);
