// FUN_14001c2c4 @ 14001c2c4

longlong * FUN_14001c2c4(longlong *param_1,short param_2)

{
  int iVar1;
  longlong lVar2;
  longlong *plVar3;
  int *piVar4;
  short *psVar5;
  bool bVar6;
  short sVar7;
  uint uVar8;
  error_code *peVar9;
  ulonglong uVar10;
  char *pcVar11;
  ulonglong uVar12;
  longlong *local_88;
  char local_80;
  undefined4 local_78 [4];
  failure local_68 [48];
  
  uVar10 = 0;
  uVar8 = 0;
  FUN_1400036b0(&local_88,param_1);
  if (local_80 != '\0') {
    lVar2 = *(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1);
    uVar12 = uVar10;
    if (1 < lVar2) {
      uVar12 = lVar2 - 1;
    }
    if ((*(uint *)((longlong)*(int *)(*param_1 + 4) + 0x18 + (longlong)param_1) & 0x1c0) == 0x40) {
LAB_14001c3a3:
      plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
      if ((*(longlong *)plVar3[8] == 0) || (piVar4 = (int *)plVar3[0xb], *piVar4 < 1)) {
        param_2 = (**(code **)(*plVar3 + 0x18))();
      }
      else {
        *piVar4 = *piVar4 + -1;
        psVar5 = *(short **)plVar3[8];
        *(short **)plVar3[8] = psVar5 + 1;
        *psVar5 = param_2;
      }
      if (param_2 == -1) {
        uVar10 = 4;
      }
      while ((uVar8 = (uint)uVar10, uVar8 == 0 && (0 < (longlong)uVar12))) {
        sVar7 = *(short *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if ((*(longlong *)plVar3[8] == 0) || (piVar4 = (int *)plVar3[0xb], *piVar4 < 1)) {
          sVar7 = (**(code **)(*plVar3 + 0x18))();
        }
        else {
          *piVar4 = *piVar4 + -1;
          psVar5 = *(short **)plVar3[8];
          *(short **)plVar3[8] = psVar5 + 1;
          *psVar5 = sVar7;
        }
        uVar12 = uVar12 - 1;
        uVar8 = 4;
        if (sVar7 != -1) {
          uVar8 = 0;
        }
        uVar10 = (ulonglong)uVar8;
      }
    }
    else {
      while (uVar8 = (uint)uVar10, uVar8 == 0) {
        if ((longlong)uVar12 < 1) goto LAB_14001c3a3;
        sVar7 = *(short *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if ((*(longlong *)plVar3[8] == 0) || (piVar4 = (int *)plVar3[0xb], *piVar4 < 1)) {
          sVar7 = (**(code **)(*plVar3 + 0x18))();
        }
        else {
          *piVar4 = *piVar4 + -1;
          psVar5 = *(short **)plVar3[8];
          *(short **)plVar3[8] = psVar5 + 1;
          *psVar5 = sVar7;
        }
        uVar12 = uVar12 - 1;
        uVar8 = 4;
        if (sVar7 != -1) {
          uVar8 = 0;
        }
        uVar10 = (ulonglong)uVar8;
      }
    }
  }
  *(undefined8 *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1) = 0;
  iVar1 = *(int *)(*param_1 + 4);
  uVar8 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
          uVar8 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar8;
  uVar8 = uVar8 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
  if (uVar8 != 0) {
    if ((uVar8 & 4) == 0) {
      pcVar11 = "ios_base::failbit set";
      if ((uVar8 & 2) == 0) {
        pcVar11 = "ios_base::eofbit set";
      }
    }
    else {
      pcVar11 = "ios_base::badbit set";
    }
    peVar9 = (error_code *)FUN_1400071e4(local_78,1);
    std::ios_base::failure::failure(local_68,pcVar11,peVar9);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f448);
  }
  bVar6 = __uncaught_exception();
  if (!bVar6) {
    FUN_140004b20(local_88);
  }
  plVar3 = *(longlong **)((longlong)*(int *)(*local_88 + 4) + 0x48 + (longlong)local_88);
  if (plVar3 != (longlong *)0x0) {
    (**(code **)(*plVar3 + 0x10))();
  }
  return param_1;
}

