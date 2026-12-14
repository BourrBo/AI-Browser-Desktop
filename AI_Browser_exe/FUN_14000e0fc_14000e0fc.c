// FUN_14000e0fc @ 14000e0fc

ulonglong FUN_14000e0fc(longlong *param_1,char param_2)

{
  int iVar1;
  longlong lVar2;
  longlong *plVar3;
  bool bVar4;
  char cVar5;
  short sVar6;
  ulonglong uVar7;
  _Facet_base *p_Var8;
  undefined8 *puVar9;
  error_code *peVar10;
  uint uVar11;
  char *pcVar12;
  longlong lVar13;
  undefined4 local_78 [2];
  longlong *local_70;
  failure local_68 [40];
  failure local_40 [40];
  
  lVar13 = (longlong)*(int *)(*param_1 + 4);
  uVar11 = *(uint *)(lVar13 + 0x10 + (longlong)param_1);
  if (uVar11 == 0) {
    plVar3 = *(longlong **)(lVar13 + 0x50 + (longlong)param_1);
    if (plVar3 != (longlong *)0x0) {
      FUN_140006674(plVar3);
    }
    bVar4 = false;
    if ((param_2 == '\0') &&
       ((*(byte *)((longlong)*(int *)(*param_1 + 4) + 0x18 + (longlong)param_1) & 1) != 0)) {
      plVar3 = *(longlong **)
                (*(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x40 + (longlong)param_1) + 8);
      local_70 = plVar3;
      (**(code **)(*plVar3 + 8))(plVar3);
      p_Var8 = FUN_140002bf4((longlong)local_78);
      if (plVar3 != (longlong *)0x0) {
        puVar9 = (undefined8 *)(**(code **)(*plVar3 + 0x10))(plVar3);
        if (puVar9 != (undefined8 *)0x0) {
          (**(code **)*puVar9)(puVar9,1);
        }
      }
      plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
      if ((*(short **)plVar3[7] == (short *)0x0) || (*(int *)plVar3[10] < 1)) {
        sVar6 = (**(code **)(*plVar3 + 0x30))();
      }
      else {
        sVar6 = **(short **)plVar3[7];
      }
      while (sVar6 != -1) {
        cVar5 = (**(code **)(*(longlong *)p_Var8 + 0x20))(p_Var8);
        if (cVar5 == '\0') goto LAB_14000e22c;
        sVar6 = FUN_1400123bc(*(longlong **)
                               ((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1));
      }
      bVar4 = true;
LAB_14000e22c:
      if (bVar4) {
        iVar1 = *(int *)(*param_1 + 4);
        uVar11 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
                 *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x14 | 3;
        *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar11;
        uVar11 = uVar11 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
        if (uVar11 != 0) {
          if ((uVar11 & 4) == 0) {
            pcVar12 = "ios_base::failbit set";
            if ((uVar11 & 2) == 0) {
              pcVar12 = "ios_base::eofbit set";
            }
          }
          else {
            pcVar12 = "ios_base::badbit set";
          }
          peVar10 = (error_code *)FUN_1400071e4(local_78,1);
          std::ios_base::failure::failure(local_40,pcVar12,peVar10);
                    /* WARNING: Subroutine does not return */
          _CxxThrowException(local_40,(ThrowInfo *)&DAT_14006f448);
        }
      }
    }
    uVar7 = CONCAT71((int7)((ulonglong)*param_1 >> 8),
                     *(int *)((longlong)*(int *)(*param_1 + 4) + 0x10 + (longlong)param_1) == 0);
  }
  else {
    lVar2 = *(longlong *)(lVar13 + 0x48 + (longlong)param_1);
    uVar11 = ~-(uint)(lVar2 != 0) & 4 | uVar11 & 0x15 | 2;
    *(uint *)(lVar13 + 0x10 + (longlong)param_1) = uVar11;
    uVar11 = uVar11 & *(uint *)(lVar13 + 0x14 + (longlong)param_1);
    if (uVar11 != 0) {
      if ((uVar11 & 4) == 0) {
        pcVar12 = "ios_base::failbit set";
        if ((uVar11 & 2) == 0) {
          pcVar12 = "ios_base::eofbit set";
        }
      }
      else {
        pcVar12 = "ios_base::badbit set";
      }
      peVar10 = (error_code *)FUN_1400071e4(local_78,1);
      std::ios_base::failure::failure(local_68,pcVar12,peVar10);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f448);
    }
    uVar7 = -lVar2 & 0xffffffffffffff00;
  }
  return uVar7;
}

