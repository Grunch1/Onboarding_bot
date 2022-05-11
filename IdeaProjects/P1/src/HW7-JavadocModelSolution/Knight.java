/**
 * The <code>Knight</code> class contains the behaviour of knight pieces.
 * 
 * @author Hovak Abramian <a href="mailto:hovag.abramian@aua.am">hovag.abramian@aua.am</a>
 * @author Varduhi Yeghiazaryan <a href="mailto:vyeghiazaryan@aua.am">vyeghiazaryan@aua.am</a>
 * @version 1.0
 * @since 1.0
 */
public class Knight {
    /**
     * Generates and returns a set of all the positions into which a knight
     * might perform a valid move from a given position in the given ongoing
     * chess game.
     *
     * @param chess     the ongoing <code>Chess</code> game
     * @param p         the position of the knight
     * @return          a <code>Position</code> array with all the positions
     *                  that a knight can move into from position <code>p</code>
     */
    public static Position[] reachablePositions(Chess chess, Position p) {
        int[][] pattern = {
                {p.getRank() + 2, p.getFile() + 1},
                {p.getRank() + 2, p.getFile() - 1},
                {p.getRank() - 2, p.getFile() + 1},
                {p.getRank() - 2, p.getFile() - 1},

                {p.getRank() + 1, p.getFile() + 2},
                {p.getRank() + 1, p.getFile() - 2},
                {p.getRank() - 1, p.getFile() + 2},
                {p.getRank() - 1, p.getFile() - 2}
        };

        Position[] result = new Position[0];

        for (int i = 0; i < pattern.length; i++) {
            Position potential = Position.generateFromRankAndFile(pattern[i][0],
                                                                  pattern[i][1]);
            if (potential != null && 
                    (chess.isEmpty(potential) ||
                     chess.isWhitePieceAt(potential) != chess.isWhitePieceAt(p)
                    )
            )
                result = Position.appendPositionToArray(result, potential);
        }

        return result;
    }
}
