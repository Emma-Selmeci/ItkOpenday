import {
    Title,
    Text,
    Paper,
    SimpleGrid
} from "@mantine/core"

export default function Dashboard() {

return (
    <>
        <Title order={2} mb="xs">
            Welcome! Wilkommen!
        </Title>

        <Text c="dimmed" mb="xl">
            Welcome to the university open days app!
        </Text>

        <SimpleGrid cols={{base: 1, sm: 2, lg: 3}}>

            <Paper shadow="sm" p="lg" radius="md" withBorder>
                <Title order={3}>Upcoming Events</Title>
                <Text c="dimmed" mt="sm">
                    View upcoming university events
                </Text>
            </Paper>

            <Paper shadow="sm" p="lg" radius="md" withBorder>
                <Title order={3}>Schedule</Title>
                <Text c="dimmed" mt="sm">
                    Check the event timetable
                </Text>
            </Paper>

            <Paper shadow="sm" p="lg" radius="md" withBorder>
                <Title order={3}>Campus map</Title>
                <Text c="dimmed" mt="sm">
                    Exlore the university campus
                </Text>
            </Paper>

        </SimpleGrid>
    </>
)

}