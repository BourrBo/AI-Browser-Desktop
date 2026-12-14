// FUN_14001309c @ 14001309c

longlong * FUN_14001309c(longlong *param_1,undefined8 param_2,ulonglong param_3)

{
  byte bVar1;
  byte *pbVar2;
  longlong *plVar3;
  bool bVar4;
  uint uVar5;
  ulonglong uVar6;
  error_code *peVar7;
  int iVar8;
  uint uVar9;
  char *pcVar10;
  longlong lVar11;
  longlong *local_60;
  char local_58;
  undefined4 local_50 [4];
  failure local_40 [40];
  
  uVar9 = 0;
  uVar6 = *(ulonglong *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1);
  if (((longlong)uVar6 < 1) || (uVar6 <= param_3)) {
    lVar11 = 0;
  }
  else {
    lVar11 = uVar6 - param_3;
  }
  FUN_1400036b0(&local_60,param_1);
  if (local_58 == '\0') {
    uVar9 = 4;
  }
  else {
    if ((*(uint *)((longlong)*(int *)(*param_1 + 4) + 0x18 + (longlong)param_1) & 0x1c0) != 0x40) {
      for (; lVar11 != 0; lVar11 = lVar11 + -1) {
        bVar1 = *(byte *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if (*(longlong *)plVar3[8] == 0) {
          iVar8 = 0;
        }
        else {
          iVar8 = *(int *)plVar3[0xb];
        }
        uVar5 = (uint)bVar1;
        if (iVar8 < 1) {
          uVar5 = (**(code **)(*plVar3 + 0x18))(plVar3);
        }
        else {
          *(int *)plVar3[0xb] = *(int *)plVar3[0xb] + -1;
          pbVar2 = *(byte **)plVar3[8];
          *(byte **)plVar3[8] = pbVar2 + 1;
          *pbVar2 = bVar1;
        }
        if (uVar5 == 0xffffffff) {
          uVar9 = 4;
          goto LAB_1400131a6;
        }
      }
    }
    plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
    uVar6 = (**(code **)(*plVar3 + 0x48))(plVar3,param_2,param_3);
    if (uVar6 == param_3) {
LAB_1400131a6:
      do {
        if (lVar11 == 0) goto LAB_14001320d;
        bVar1 = *(byte *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if (*(longlong *)plVar3[8] == 0) {
          iVar8 = 0;
        }
        else {
          iVar8 = *(int *)plVar3[0xb];
        }
        uVar5 = (uint)bVar1;
        if (iVar8 < 1) {
          uVar5 = (**(code **)(*plVar3 + 0x18))();
        }
        else {
          *(int *)plVar3[0xb] = *(int *)plVar3[0xb] + -1;
          pbVar2 = *(byte **)plVar3[8];
          *(byte **)plVar3[8] = pbVar2 + 1;
          *pbVar2 = bVar1;
        }
        if (uVar5 == 0xffffffff) break;
        lVar11 = lVar11 + -1;
      } while( true );
    }
    uVar9 = 4;
LAB_14001320d:
    *(undefined8 *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1) = 0;
  }
  iVar8 = *(int *)(*param_1 + 4);
  uVar9 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar8 + 0x48) != 0) & 4 |
          uVar9 | *(uint *)((longlong)param_1 + (longlong)iVar8 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar8 + 0x10) = uVar9;
  uVar9 = uVar9 & *(uint *)((longlong)param_1 + (longlong)iVar8 + 0x14);
  if (uVar9 == 0) {
    bVar4 = __uncaught_exception();
    if (!bVar4) {
      FUN_140004b20(local_60);
    }
    plVar3 = *(longlong **)((longlong)*(int *)(*local_60 + 4) + 0x48 + (longlong)local_60);
    if (plVar3 != (longlong *)0x0) {
      (**(code **)(*plVar3 + 0x10))();
    }
    return param_1;
  }
  if ((uVar9 & 4) == 0) {
    pcVar10 = "ios_base::failbit set";
    if ((uVar9 & 2) == 0) {
      pcVar10 = "ios_base::eofbit set";
    }
  }
  else {
    pcVar10 = "ios_base::badbit set";
  }
  peVar7 = (error_code *)FUN_1400071e4(local_50,1);
  std::ios_base::failure::failure(local_40,pcVar10,peVar7);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_40,(ThrowInfo *)&DAT_14006f448);
}

