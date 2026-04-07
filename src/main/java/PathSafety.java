import java.nio.file.Path;

public class PathSafety {
    public static Path safeResolve(Path base, Path input){
        Path subpath = base.resolve(input).normalize();
        if (subpath.startsWith(base)) {
            return subpath;
        }
        throw new IllegalArgumentException("Not a valid path");
    }
}
