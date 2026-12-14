// FUN_140012e50 @ 140012e50

longlong * FUN_140012e50(longlong *param_1,char *param_2)

{
  byte bVar1;
  byte *pbVar2;
  longlong *plVar3;
  bool bVar4;
  uint uVar5;
  size_t sVar6;
  size_t sVar7;
  error_code *peVar8;
  int iVar9;
  uint uVar10;
  char *pcVar11;
  longlong lVar12;
  longlong *local_78;
  char local_70;
  undefined4 local_68 [4];
  failure local_58 [48];
  
  uVar10 = 0;
  sVar6 = strlen(param_2);
  lVar12 = *(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1);
  if ((lVar12 < 1) || (lVar12 <= (longlong)sVar6)) {
    lVar12 = 0;
  }
  else {
    lVar12 = lVar12 - sVar6;
  }
  FUN_1400036b0(&local_78,param_1);
  if (local_70 == '\0') {
    uVar10 = 4;
  }
  else {
    if ((*(uint *)((longlong)*(int *)(*param_1 + 4) + 0x18 + (longlong)param_1) & 0x1c0) != 0x40) {
      for (; 0 < lVar12; lVar12 = lVar12 + -1) {
        bVar1 = *(byte *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if (*(longlong *)plVar3[8] == 0) {
          iVar9 = 0;
        }
        else {
          iVar9 = *(int *)plVar3[0xb];
        }
        uVar5 = (uint)bVar1;
        if (iVar9 < 1) {
          uVar5 = (**(code **)(*plVar3 + 0x18))(plVar3);
        }
        else {
          *(int *)plVar3[0xb] = *(int *)plVar3[0xb] + -1;
          pbVar2 = *(byte **)plVar3[8];
          *(byte **)plVar3[8] = pbVar2 + 1;
          *pbVar2 = bVar1;
        }
        if (uVar5 == 0xffffffff) goto LAB_140012fb6;
      }
    }
    plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
    sVar7 = (**(code **)(*plVar3 + 0x48))(plVar3,param_2,sVar6);
    if (sVar7 == sVar6) {
      for (; 0 < lVar12; lVar12 = lVar12 + -1) {
        bVar1 = *(byte *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if (*(longlong *)plVar3[8] == 0) {
          iVar9 = 0;
        }
        else {
          iVar9 = *(int *)plVar3[0xb];
        }
        uVar5 = (uint)bVar1;
        if (iVar9 < 1) {
          uVar5 = (**(code **)(*plVar3 + 0x18))();
        }
        else {
          *(int *)plVar3[0xb] = *(int *)plVar3[0xb] + -1;
          pbVar2 = *(byte **)plVar3[8];
          *(byte **)plVar3[8] = pbVar2 + 1;
          *pbVar2 = bVar1;
        }
        if (uVar5 == 0xffffffff) goto LAB_140012fb6;
      }
    }
    else {
LAB_140012fb6:
      uVar10 = 4;
    }
    *(undefined8 *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1) = 0;
  }
  iVar9 = *(int *)(*param_1 + 4);
  uVar10 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar9 + 0x48) != 0) & 4 |
           uVar10 | *(uint *)((longlong)param_1 + (longlong)iVar9 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar9 + 0x10) = uVar10;
  uVar10 = uVar10 & *(uint *)((longlong)param_1 + (longlong)iVar9 + 0x14);
  if (uVar10 != 0) {
    if ((uVar10 & 4) == 0) {
      pcVar11 = "ios_base::failbit set";
      if ((uVar10 & 2) == 0) {
        pcVar11 = "ios_base::eofbit set";
      }
    }
    else {
      pcVar11 = "ios_base::badbit set";
    }
    peVar8 = (error_code *)FUN_1400071e4(local_68,1);
    std::ios_base::failure::failure(local_58,pcVar11,peVar8);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f448);
  }
  bVar4 = __uncaught_exception();
  if (!bVar4) {
    FUN_140004b20(local_78);
  }
  plVar3 = *(longlong **)((longlong)*(int *)(*local_78 + 4) + 0x48 + (longlong)local_78);
  if (plVar3 != (longlong *)0x0) {
    (**(code **)(*plVar3 + 0x10))();
  }
  return param_1;
}

