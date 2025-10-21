package com.tennisteam.model;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class MatchTest {

    @Test
    public  void testMatch1()
    {
        LocalDate expectedDate = LocalDate.of(2025, 10, 21);
        String expectedTeamA = "Warriors";
        String expectedTeamB = "Titans";
        String expectedPlayerA = "John Smith";
        String expectedPlayerB = "Jane Doe";
        String expectedScoreA = "6, 7";
        String expectedScoreB = "2, 5";

        Match match = new Match(expectedDate, expectedTeamA, expectedTeamB, expectedPlayerA, expectedPlayerB, expectedScoreA, expectedScoreB);

        assertNotNull(match);
        assertEquals(expectedDate, match.getDate());
        assertEquals(expectedTeamA, match.getTeamA());
        assertEquals(expectedTeamB, match.getTeamB());
        assertEquals(expectedPlayerA, match.getPlayerA());
        assertEquals(expectedPlayerB, match.getPlayerB());
        assertEquals(expectedScoreA, match.getScoreA());
        assertEquals(expectedScoreB, match.getScoreB());
    }

    @Test
    public  void testMatch2()
    {
        LocalDate expectedDate = LocalDate.of(2025, 10, 23);
        String expectedTeamA = "Bugs";
        String expectedTeamB = "Heat";
        String expectedPlayerA = "Bob";
        String expectedPlayerB = "Jane";
        String expectedScoreA = "null, 3";
        String expectedScoreB = "6, null";

        Match match = new Match(expectedDate, expectedTeamA, expectedTeamB, expectedPlayerA, expectedPlayerB, expectedScoreA, expectedScoreB);

        assertNotNull(match);
        assertEquals(expectedDate, match.getDate());
        assertEquals(expectedTeamA, match.getTeamA());
        assertEquals(expectedTeamB, match.getTeamB());
        assertEquals(expectedPlayerA, match.getPlayerA());
        assertEquals(expectedPlayerB, match.getPlayerB());
        assertEquals(expectedScoreA, match.getScoreA());
        assertEquals(expectedScoreB, match.getScoreB());
    }

    @Test
    public void testMatch3()
    {
        LocalDate expectedDate = LocalDate.of(2022, 8, 13);
        String expectedTeamA = "";
        String expectedTeamB = "Patriots";
        String expectedPlayerA = "Bob Dylan";
        String expectedPlayerB = "Jane Golden";
        String expectedScoreA = "1, 3";
        String expectedScoreB = "1, 2";

        Match match = new Match(expectedDate, expectedTeamA, expectedTeamB, expectedPlayerA, expectedPlayerB, expectedScoreA, expectedScoreB);

        assertNotNull(match);
        assertEquals(expectedDate, match.getDate());
        assertEquals(expectedTeamA, match.getTeamA());
        assertEquals(expectedTeamB, match.getTeamB());
        assertEquals(expectedPlayerA, match.getPlayerA());
        assertEquals(expectedPlayerB, match.getPlayerB());
        assertEquals(expectedScoreA, match.getScoreA());
        assertEquals(expectedScoreB, match.getScoreB());
    }

    @Test
    public void testMatch4Empty()
    {
        LocalDate expectedDate = LocalDate.of(2026, 8, 13);
        String expectedTeamA = "";
        String expectedTeamB = "";
        String expectedPlayerA = "";
        String expectedPlayerB = "";
        String expectedScoreA = "";
        String expectedScoreB = "";

        Match match = new Match(expectedDate, expectedTeamA, expectedTeamB, expectedPlayerA, expectedPlayerB, expectedScoreA, expectedScoreB);

        assertNotNull(match);
        assertEquals(expectedDate, match.getDate());
        assertEquals(expectedTeamA, match.getTeamA());
        assertEquals(expectedTeamB, match.getTeamB());
        assertEquals(expectedPlayerA, match.getPlayerA());
        assertEquals(expectedPlayerB, match.getPlayerB());
        assertEquals(expectedScoreA, match.getScoreA());
        assertEquals(expectedScoreB, match.getScoreB());
    }


    @ParameterizedTest
    @CsvSource({
            "2025-10-21, Warriors, Titans, John Smith, Jane Doe, 6,7, 2,5",
            "2025-10-23, Bugs, Heat, Bob, Jane, null,3, 6,null",
            "2025-10-25, Hornets, Jazz, Anthony, Chris, null, null",
            "2025-10-27, 76ers, null, GreekFreak, Embid, 1,2, 3,4",
            "2025-10-29, null, null, null, null, null,null, null,null"
    })

    void testMatch(String dateStr, String teamA, String teamB, String playerA, String playerB, String scoreA, String scoreB)
    {

        LocalDate date = LocalDate.parse(dateStr);
        Match match = new Match(date, teamA, teamB, playerA, playerB, scoreA, scoreB);

        assertEquals(date, match.getDate());
        assertEquals(teamA, match.getTeamA());
        assertEquals(teamB, match.getTeamB());
        assertEquals(playerA, match.getPlayerA());
        assertEquals(playerB, match.getPlayerB());
        assertEquals(scoreA, match.getScoreA());
        assertEquals(scoreB, match.getScoreB());
    }


}