import exware.AbstractExwareBuilder;

/**
 * Version 1
 * @author martin
 */
public class Build extends AbstractExwareBuilder
{
    public Build()
    {
        super("de.exware.rre");
    }
    
    @Override
    public void compile() throws Exception
    {
//        addDependency(new ExwareDependency("de.exware.log", null));
        super.compile();
    }
    
    @Override
    public void localRepo() throws Exception
    {
        super.localRepo();
    }
}
