# Tickets

## Event times

Create and update requests include `start` and `end` as local date-times and
`timeZone` as a Java-supported IANA zone ID, for example:

```json
{
  "start": "2027-06-15T18:00:00",
  "end": "2027-06-15T22:00:00",
  "timeZone": "America/New_York"
}
```

These are only the time-related request fields. Both dates are required, start
must be before end, and local times that are nonexistent or ambiguous because of
clock changes are rejected. The backend stores the resolved instants and the
zone. Event responses return UTC instants and `timeZone`; ticket details return
`eventStart`, `eventEnd`, and `eventTimeZone`. QR and manual ticket validation
return `EXPIRED` at or after the event end.

The instant is fixed at save time; future time-zone rule changes can change the
local time displayed for that instant.

Existing zone-less event times cannot be converted safely without knowing their
actual zones. Emptying tables alone does not change their schema. For a fresh
development database, recreate the schema so Hibernate creates the event start
and end columns as `timestamp with time zone` and adds the non-null time-zone
column. Do not rely on `ddl-auto: update` to migrate existing data or column
types. The obsolete non-null `qr_codes.status` column from earlier versions
also needs to be removed from an existing schema before new QR codes can be saved.
