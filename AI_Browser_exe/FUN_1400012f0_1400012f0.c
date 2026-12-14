// FUN_1400012f0 @ 1400012f0

longlong * FUN_1400012f0(longlong *param_1,char *param_2)

{
  int iVar1;
  longlong lVar2;
  int *piVar3;
  short *psVar4;
  longlong *plVar5;
  bool bVar6;
  short sVar7;
  size_t sVar8;
  _Facet_base *p_Var9;
  undefined8 *puVar10;
  error_code *peVar11;
  uint uVar12;
  char *pcVar13;
  ulonglong uVar14;
  ulonglong uVar15;
  longlong *local_88;
  char local_80;
  undefined4 local_78 [2];
  longlong *local_70;
  failure local_68 [48];
  
  uVar14 = 0;
  sVar8 = strlen(param_2);
  lVar2 = *(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1);
  uVar15 = uVar14;
  if ((0 < lVar2) && ((longlong)sVar8 < lVar2)) {
    uVar15 = lVar2 - sVar8;
  }
  FUN_1400036b0(&local_88,param_1);
  if (local_80 != '\0') {
    plVar5 = *(longlong **)
              (*(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x40 + (longlong)param_1) + 8);
    local_70 = plVar5;
    (**(code **)(*plVar5 + 8))(plVar5);
    p_Var9 = FUN_140002bf4((longlong)local_78);
    if ((plVar5 != (longlong *)0x0) &&
       (puVar10 = (undefined8 *)(**(code **)(*plVar5 + 0x10))(plVar5), puVar10 != (undefined8 *)0x0)
       ) {
      (**(code **)*puVar10)(puVar10);
    }
    if ((*(uint *)((longlong)*(int *)(*param_1 + 4) + 0x18 + (longlong)param_1) & 0x1c0) != 0x40) {
      for (; uVar14 = 0, 0 < (longlong)uVar15; uVar15 = uVar15 - 1) {
        sVar7 = *(short *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
        plVar5 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
        if ((*(longlong *)plVar5[8] == 0) || (piVar3 = (int *)plVar5[0xb], *piVar3 < 1)) {
          sVar7 = (**(code **)(*plVar5 + 0x18))();
        }
        else {
          *piVar3 = *piVar3 + -1;
          psVar4 = *(short **)plVar5[8];
          *(short **)plVar5[8] = psVar4 + 1;
          *psVar4 = sVar7;
        }
        if (sVar7 == -1) {
          uVar14 = 4;
          break;
        }
      }
    }
    do {
      uVar12 = (uint)uVar14;
      if (uVar12 != 0) goto LAB_14000150f;
      if ((longlong)sVar8 < 1) goto LAB_1400014b3;
      sVar7 = (**(code **)(*(longlong *)p_Var9 + 0x60))(p_Var9,*param_2);
      plVar5 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
      if ((*(longlong *)plVar5[8] == 0) || (piVar3 = (int *)plVar5[0xb], *piVar3 < 1)) {
        sVar7 = (**(code **)(*plVar5 + 0x18))();
      }
      else {
        *piVar3 = *piVar3 + -1;
        psVar4 = *(short **)plVar5[8];
        *(short **)plVar5[8] = psVar4 + 1;
        *psVar4 = sVar7;
      }
      sVar8 = sVar8 - 1;
      param_2 = param_2 + 1;
      uVar12 = 4;
      if (sVar7 != -1) {
        uVar12 = 0;
      }
      uVar14 = (ulonglong)uVar12;
    } while( true );
  }
  uVar12 = 4;
LAB_140001531:
  iVar1 = *(int *)(*param_1 + 4);
  uVar12 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
           uVar12 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar12;
  uVar12 = uVar12 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
  if (uVar12 != 0) {
    if ((uVar12 & 4) == 0) {
      pcVar13 = "ios_base::failbit set";
      if ((uVar12 & 2) == 0) {
        pcVar13 = "ios_base::eofbit set";
      }
    }
    else {
      pcVar13 = "ios_base::badbit set";
    }
    peVar11 = (error_code *)FUN_1400071e4(local_78,1);
    std::ios_base::failure::failure(local_68,pcVar13,peVar11);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f448);
  }
  bVar6 = __uncaught_exception();
  if (!bVar6) {
    FUN_140004b20(local_88);
  }
  plVar5 = *(longlong **)((longlong)*(int *)(*local_88 + 4) + 0x48 + (longlong)local_88);
  if (plVar5 != (longlong *)0x0) {
    (**(code **)(*plVar5 + 0x10))();
  }
  return param_1;
LAB_1400014b3:
  if ((longlong)uVar15 < 1) goto LAB_14000150f;
  sVar7 = *(short *)((longlong)*(int *)(*param_1 + 4) + 0x58 + (longlong)param_1);
  plVar5 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
  if ((*(longlong *)plVar5[8] == 0) || (piVar3 = (int *)plVar5[0xb], *piVar3 < 1)) {
    sVar7 = (**(code **)(*plVar5 + 0x18))();
  }
  else {
    *piVar3 = *piVar3 + -1;
    psVar4 = *(short **)plVar5[8];
    *(short **)plVar5[8] = psVar4 + 1;
    *psVar4 = sVar7;
  }
  if (sVar7 == -1) {
    uVar12 = 4;
    goto LAB_14000150f;
  }
  uVar15 = uVar15 - 1;
  goto LAB_1400014b3;
LAB_14000150f:
  *(undefined8 *)((longlong)*(int *)(*param_1 + 4) + 0x28 + (longlong)param_1) = 0;
  goto LAB_140001531;
}

