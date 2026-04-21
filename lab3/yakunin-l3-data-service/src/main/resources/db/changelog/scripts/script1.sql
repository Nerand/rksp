DROP TABLE IF EXISTS public.user_event;

CREATE TABLE public.user_event (
    id          BIGSERIAL PRIMARY KEY,
    event_type  TEXT NOT NULL,
    event_time  TIMESTAMPTZ NOT NULL
);

CREATE INDEX idx_userevent_time ON public.user_event(event_time);
CREATE INDEX idx_userevent_type ON public.user_event(event_type);

INSERT INTO public.user_event (event_type, event_time) VALUES
('LOGIN', NOW() - INTERVAL '3 hour'),
('LOGOUT', NOW() - INTERVAL '2 hour'),
('PURCHASE', NOW() - INTERVAL '90 minute'),
('LOGIN', NOW() - INTERVAL '30 minute');
