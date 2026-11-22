import {
    AppShell,
    Burger,
    Group,
    NavLink,
    Title
} from "@mantine/core"

import { useDisclosure } from "@mantine/hooks"

import {
    IconHome,
    IconCalendarEvent,
    IconMap,
    IconUser
} from "@tabler/icons-react"

export default function MainLayout({
    children
}: {
    children: React.ReactNode
}) {

    const [opened, { toggle }] = useDisclosure();

    return (
        <AppShell
            header={{height: 60}}
            navbar={{
                width: 250,
                breakpoint: "sm",
                collapsed: {mobile: !opened}
            }}
            padding="md"
        >
            <AppShell.Header>
                <Group h="100%" px="md">
                    <Burger
                        opened={opened}
                        onClick={toggle}
                        hiddenFrom="sm"
                        size="sm"
                    />

                    <Title order={3}>
                        University Open Day
                    </Title>
                </Group>
            </AppShell.Header>

            <AppShell.Navbar p="md">

                <NavLink
                    label="Dashboard"
                    leftSection={<IconHome size={20}/>}
                />

                <NavLink
                    label="Events"
                    leftSection={<IconCalendarEvent size={20}/>}
                />

                <NavLink
                    label="Campus Map"
                    leftSection={<IconMap size={20}/>}
                />

                <NavLink
                    label="Profile"
                    leftSection={<IconUser size={20}/>}
                />

            </AppShell.Navbar>

            <AppShell.Main>
                {children}
            </AppShell.Main>

        </AppShell>
    )
}