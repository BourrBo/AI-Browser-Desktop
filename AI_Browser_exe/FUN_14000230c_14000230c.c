// FUN_14000230c @ 14000230c

longlong * FUN_14000230c(longlong *param_1,undefined8 param_2,ulonglong param_3)

{
  int iVar1;
  int *piVar2;
  short *psVar3;
  longlong *plVar4;
  bool bVar5;
  short sVar6;
  ulonglong uVar7;
  error_code *peVar8;
  uint uVar9;
  char *pcVar10;
  longlong lVar11;
  longlong *local_70;
  char local_68;
  undefined4 local_60 [4];
  failure local_50 [40];
  
  uVar9 = 0;
  uVar7 = *(ulonglong *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1);
  if (((longlong)uVar7 < 1) || (uVar7 <= param_3)) {
    lVar11 = 0;
  }
  else {
    lVar11 = uVar7 - param_3;
  }
  FUN_1400036b0(&local_70,param_1);
  if (local_68 == '\0') {
    uVar9 = 4;
  }
  else {
    if ((*(uint *)((longlong)*(int *)(*param_1 + 4) + 0x18 + (longlong)param_1) & 0x1c0) != 0x40) {
      for (; lVar11 != 0; lVar11 = lVar11 + -1) {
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
        if (sVar6 == -1) {
          uVar9 = 4;
          goto LAB_140002411;
        }
      }
    }
    plVar4 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
    uVar7 = (**(code **)(*plVar4 + 0x48))(plVar4,param_2,param_3);
    if (uVar7 == param_3) {
LAB_140002411:
      do {
        if (lVar11 == 0) goto LAB_14000246f;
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
        if (sVar6 == -1) break;
        lVar11 = lVar11 + -1;
      } while( true );
    }
    uVar9 = 4;
LAB_14000246f:
    *(undefined8 *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1) = 0;
  }
  iVar1 = *(int *)(*param_1 + 4);
  uVar9 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
          uVar9 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar9;
  uVar9 = uVar9 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
  if (uVar9 == 0) {
    bVar5 = __uncaught_exception();
    if (!bVar5) {
      FUN_140004b20(local_70);
    }
    plVar4 = *(longlong **)((longlong)*(int *)(*local_70 + 4) + 0x48 + (longlong)local_70);
    if (plVar4 != (longlong *)0x0) {
      (**(code **)(*plVar4 + 0x10))();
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
  peVar8 = (error_code *)FUN_1400071e4(local_60,1);
  std::ios_base::failure::failure(local_50,pcVar10,peVar8);
                    /* WARNING: Subroutine does not return */
  _CxxThrowException(local_50,(ThrowInfo *)&DAT_14006f448);
}

