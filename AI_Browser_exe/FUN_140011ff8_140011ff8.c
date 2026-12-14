// FUN_140011ff8 @ 140011ff8

longlong * FUN_140011ff8(longlong *param_1,longlong *param_2,longlong *param_3)

{
  longlong lVar1;
  bool bVar2;
  int iVar3;
  longlong lVar4;
  longlong local_res8;
  
  local_res8 = param_3[1] + *param_3;
  if (param_1[0x10] != 0) {
    bVar2 = FUN_14000a850(param_1);
    if (bVar2) {
      iVar3 = fsetpos((FILE *)param_1[0x10],&local_res8);
      if (iVar3 == 0) {
        *(longlong *)((longlong)param_1 + 0x74) = param_3[2];
        if (*(longlong **)param_1[3] == param_1 + 0xe) {
          lVar4 = param_1[0x11];
          lVar1 = param_1[0x12];
          *(longlong *)param_1[3] = lVar4;
          *(longlong *)param_1[7] = lVar4;
          *(int *)param_1[10] = (int)lVar1 - (int)lVar4;
        }
        lVar4 = *(longlong *)((longlong)param_1 + 0x74);
        param_2[1] = 0;
        *param_2 = local_res8;
        goto LAB_140012097;
      }
    }
  }
  *param_2 = -1;
  param_2[1] = 0;
  lVar4 = 0;
LAB_140012097:
  param_2[2] = lVar4;
  return param_2;
}

