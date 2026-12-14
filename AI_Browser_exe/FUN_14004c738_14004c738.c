// FUN_14004c738 @ 14004c738

bool FUN_14004c738(uint param_1,int param_2)

{
  short sVar1;
  short *psVar2;
  int iVar3;
  __acrt_ptd *p_Var4;
  longlong lVar5;
  short *psVar6;
  bool bVar7;
  uint local_res8 [2];
  
  p_Var4 = FUN_140040054();
  iVar3 = GetLocaleInfoW(param_1 & 0x3ff | 0x400,0x20000001,(LPWSTR)local_res8,2);
  if (iVar3 == 0) {
    bVar7 = false;
  }
  else if ((param_1 == local_res8[0]) || (param_2 == 0)) {
    bVar7 = true;
  }
  else {
    psVar2 = *(short **)(p_Var4 + 0x98);
    iVar3 = 0;
    sVar1 = *psVar2;
    psVar6 = psVar2;
    while ((psVar6 = psVar6 + 1, (ushort)(sVar1 - 0x41U) < 0x1a || ((ushort)(sVar1 - 0x61U) < 0x1a))
          ) {
      iVar3 = iVar3 + 1;
      sVar1 = *psVar6;
    }
    lVar5 = -1;
    do {
      lVar5 = lVar5 + 1;
    } while (psVar2[lVar5] != 0);
    bVar7 = iVar3 != (int)lVar5;
  }
  return bVar7;
}

