// FUN_1400410b4 @ 1400410b4

double FUN_1400410b4(double param_1,int *param_2)

{
  bool bVar1;
  int iVar2;
  undefined2 uVar3;
  uint uVar4;
  int iVar5;
  undefined8 local_res8;
  double local_res10;
  
  local_res8 = 0.0;
  if (param_1 == 0.0) {
    iVar5 = 0;
  }
  else if ((((ulonglong)param_1 & 0x7ff0000000000000) == 0) &&
          ((local_res8._0_4_ = SUB84(param_1,0), ((ulonglong)param_1 >> 0x20 & 0xfffff) != 0 ||
           ((int)local_res8 != 0)))) {
    iVar5 = -0x3fd;
    bVar1 = param_1 < 0.0;
    local_res8 = param_1;
    if (((ulonglong)param_1 >> 0x30 & 0x10) == 0) {
      do {
        uVar4 = (int)((ulonglong)param_1 >> 0x20) * 2;
        if (SUB84(param_1,0) < 0) {
          uVar4 = uVar4 | 1;
        }
        iVar2 = SUB84(param_1,0) * 2;
        param_1 = (double)CONCAT44(uVar4,iVar2);
        iVar5 = iVar5 + -1;
      } while ((uVar4 & 0x100000) == 0);
      local_res8 = (double)CONCAT44(uVar4,iVar2);
    }
    uVar3 = local_res8._6_2_;
    local_res8 = (double)((ulonglong)local_res8 & 0xffefffffffffffff);
    if (bVar1) {
      local_res8 = (double)(CONCAT26(uVar3,(undefined6)local_res8) & 0xffefffffffffffff |
                           0x8000000000000000);
    }
    local_res8 = (double)((ulonglong)local_res8 & 0xbfefffffffffffff | 0x3fe0000000000000);
  }
  else {
    local_res10 = (double)((ulonglong)param_1 & 0xbfefffffffffffff | 0x3fe0000000000000);
    iVar5 = ((ushort)((ulonglong)param_1 >> 0x34) & 0x7ff) - 0x3fe;
    local_res8 = local_res10;
  }
  *param_2 = iVar5;
  return local_res8;
}

