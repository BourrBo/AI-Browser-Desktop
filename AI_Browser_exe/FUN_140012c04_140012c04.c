// FUN_140012c04 @ 140012c04

longlong * FUN_140012c04(longlong *param_1,undefined1 (*param_2) [32])

{
  int iVar1;
  int *piVar2;
  short *psVar3;
  longlong *plVar4;
  bool bVar5;
  short sVar6;
  ulonglong uVar7;
  ulonglong uVar8;
  error_code *peVar9;
  uint uVar10;
  char *pcVar11;
  longlong lVar12;
  longlong *local_78;
  char local_70;
  undefined4 local_68 [4];
  failure local_58 [48];
  
  uVar10 = 0;
  uVar7 = FUN_14002d22c(param_2);
  lVar12 = *(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1);
  if ((lVar12 < 1) || (lVar12 <= (longlong)uVar7)) {
    lVar12 = 0;
  }
  else {
    lVar12 = lVar12 - uVar7;
  }
  FUN_1400036b0(&local_78,param_1);
  if (local_70 == '\0') {
    uVar10 = 4;
  }
  else {
    if ((*(uint *)((longlong)*(int *)(*param_1 + 4) + 0x18 + (longlong)param_1) & 0x1c0) != 0x40) {
      for (; 0 < lVar12; lVar12 = lVar12 + -1) {
        sVar6 = *(short *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar4 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if ((*(longlong *)plVar4[8] == 0) || (piVar2 = (int *)plVar4[0xb], *piVar2 < 1)) {
          sVar6 = (**(code **)(*plVar4 + 0x18))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar4[8];
          *(short **)plVar4[8] = psVar3 + 1;
          *psVar3 = sVar6;
        }
        if (sVar6 == -1) goto LAB_140012d5f;
      }
    }
    plVar4 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
    uVar8 = (**(code **)(*plVar4 + 0x48))(plVar4,param_2,uVar7);
    if (uVar8 == uVar7) {
      for (; 0 < lVar12; lVar12 = lVar12 + -1) {
        sVar6 = *(short *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar4 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if ((*(longlong *)plVar4[8] == 0) || (piVar2 = (int *)plVar4[0xb], *piVar2 < 1)) {
          sVar6 = (**(code **)(*plVar4 + 0x18))();
        }
        else {
          *piVar2 = *piVar2 + -1;
          psVar3 = *(short **)plVar4[8];
          *(short **)plVar4[8] = psVar3 + 1;
          *psVar3 = sVar6;
        }
        if (sVar6 == -1) goto LAB_140012d5f;
      }
    }
    else {
LAB_140012d5f:
      uVar10 = 4;
    }
    *(undefined8 *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1) = 0;
  }
  iVar1 = *(int *)(*param_1 + 4);
  uVar10 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
           uVar10 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar10;
  uVar10 = uVar10 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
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
    peVar9 = (error_code *)FUN_1400071e4(local_68,1);
    std::ios_base::failure::failure(local_58,pcVar11,peVar9);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f448);
  }
  bVar5 = __uncaught_exception();
  if (!bVar5) {
    FUN_140004b20(local_78);
  }
  plVar4 = *(longlong **)((longlong)*(int *)(*local_78 + 4) + 0x48 + (longlong)local_78);
  if (plVar4 != (longlong *)0x0) {
    (**(code **)(*plVar4 + 0x10))();
  }
  return param_1;
}

