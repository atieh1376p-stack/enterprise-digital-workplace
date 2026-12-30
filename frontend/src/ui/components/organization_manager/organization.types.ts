export type OrgNodeLevel =
  | "organization"
  | "university"
  | "campus"
  | "vice_presidency"
  | "department"
  | "center";

export type OrgTreeNode = {
  id: string;
  title: string;
  code: string;
  level: OrgNodeLevel;
  manager?: string;
  membersCount?: number;
  status?: "active" | "pending";
  children?: OrgTreeNode[];
};