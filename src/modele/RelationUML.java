package modele;

import java.util.Objects;

public class RelationUML {
    private ClasseUML source;
    private ClasseUML cible;
    private TypeRelation type;

    public RelationUML(ClasseUML source, ClasseUML cible, TypeRelation type){
        this.source = source;
        this.cible = cible;
        this.type = type;
    }

    public ClasseUML getSource() {
        return source;
    }

    public void setSource(ClasseUML source) {
        this.source = source;
    }

    public ClasseUML getCible() {
        return cible;
    }

    public void setCible(ClasseUML cible) {
        this.cible = cible;
    }

    public TypeRelation getType() {
        return type;
    }

    public void setType(TypeRelation type) {
        this.type = type;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        RelationUML that = (RelationUML) o;
        return Objects.equals(source, that.source) && Objects.equals(cible, that.cible) && type == that.type;
    }

    @Override
    public int hashCode() {
        return Objects.hash(source, cible, type);
    }
}
