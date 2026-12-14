// FUN_14000debc @ 14000debc

ulonglong FUN_14000debc(longlong *param_1,char param_2)

{
  int iVar1;
  longlong lVar2;
  longlong *plVar3;
  bool bVar4;
  _Facet_base *p_Var5;
  undefined8 *puVar6;
  ulonglong uVar7;
  error_code *peVar8;
  uint uVar9;
  char *pcVar10;
  longlong lVar11;
  undefined4 local_78 [2];
  longlong *local_70;
  failure local_68 [40];
  failure local_40 [40];
  
  lVar11 = (longlong)*(int *)(*param_1 + 4);
  uVar9 = *(uint *)(lVar11 + 0x10 + (longlong)param_1);
  if (uVar9 == 0) {
    plVar3 = *(longlong **)(lVar11 + 0x50 + (longlong)param_1);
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
      p_Var5 = FUN_140009174((longlong)local_78);
      if (plVar3 != (longlong *)0x0) {
        puVar6 = (undefined8 *)(**(code **)(*plVar3 + 0x10))(plVar3);
        if (puVar6 != (undefined8 *)0x0) {
          (**(code **)*puVar6)(puVar6,1);
        }
      }
      plVar3 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
      if ((*(byte **)plVar3[7] == (byte *)0x0) || (*(int *)plVar3[10] < 1)) {
        uVar7 = (**(code **)(*plVar3 + 0x30))();
      }
      else {
        uVar7 = (ulonglong)**(byte **)plVar3[7];
      }
      while ((int)uVar7 != -1) {
        if ((*(byte *)(*(longlong *)(p_Var5 + 0x18) + (uVar7 & 0xff) * 2) & 0x48) == 0)
        goto LAB_14000dfdc;
        uVar9 = FUN_140012324(*(longlong **)
                               ((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1));
        uVar7 = (ulonglong)uVar9;
      }
      bVar4 = true;
LAB_14000dfdc:
      if (bVar4) {
        iVar1 = *(int *)(*param_1 + 4);
        uVar9 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
                *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x14 | 3;
        *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar9;
        uVar9 = uVar9 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
        if (uVar9 != 0) {
          if ((uVar9 & 4) == 0) {
            pcVar10 = "ios_base::failbit set";
            if ((uVar9 & 2) == 0) {
              pcVar10 = "ios_base::eofbit set";
            }
          }
          else {
            pcVar10 = "ios_base::badbit set";
          }
          peVar8 = (error_code *)FUN_1400071e4(local_78,1);
          std::ios_base::failure::failure(local_40,pcVar10,peVar8);
                    /* WARNING: Subroutine does not return */
          _CxxThrowException(local_40,(ThrowInfo *)&DAT_14006f448);
        }
      }
    }
    uVar7 = CONCAT71((int7)((ulonglong)*param_1 >> 8),
                     *(int *)((longlong)*(int *)(*param_1 + 4) + 0x10 + (longlong)param_1) == 0);
  }
  else {
    lVar2 = *(longlong *)(lVar11 + 0x48 + (longlong)param_1);
    uVar9 = ~-(uint)(lVar2 != 0) & 4 | uVar9 & 0x15 | 2;
    *(uint *)(lVar11 + 0x10 + (longlong)param_1) = uVar9;
    uVar9 = uVar9 & *(uint *)(lVar11 + 0x14 + (longlong)param_1);
    if (uVar9 != 0) {
      if ((uVar9 & 4) == 0) {
        pcVar10 = "ios_base::failbit set";
        if ((uVar9 & 2) == 0) {
          pcVar10 = "ios_base::eofbit set";
        }
      }
      else {
        pcVar10 = "ios_base::badbit set";
      }
      peVar8 = (error_code *)FUN_1400071e4(local_78,1);
      std::ios_base::failure::failure(local_68,pcVar10,peVar8);
                    /* WARNING: Subroutine does not return */
      _CxxThrowException(local_68,(ThrowInfo *)&DAT_14006f448);
    }
    uVar7 = -lVar2 & 0xffffffffffffff00;
  }
  return uVar7;
}

