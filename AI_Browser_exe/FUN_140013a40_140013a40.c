// FUN_140013a40 @ 140013a40

longlong * FUN_140013a40(longlong *param_1,undefined4 param_2)

{
  int iVar1;
  longlong *plVar2;
  bool bVar3;
  _Facet_base *p_Var4;
  undefined8 *puVar5;
  error_code *peVar6;
  char *pcVar7;
  uint uVar8;
  longlong lVar9;
  longlong *local_88;
  char local_80;
  uint local_78 [2];
  longlong *plStack_70;
  char local_68 [16];
  failure local_58 [48];
  
  FUN_1400036b0(&local_88,param_1);
  uVar8 = 0;
  if (local_80 != '\0') {
    plVar2 = *(longlong **)
              (*(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x40 + (longlong)param_1) + 8);
    plStack_70 = plVar2;
    (**(code **)(*plVar2 + 8))(plVar2);
    p_Var4 = FUN_140013638((longlong)local_78);
    if ((plVar2 != (longlong *)0x0) &&
       (puVar5 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2), puVar5 != (undefined8 *)0x0))
    {
      (**(code **)*puVar5)(puVar5,1);
    }
    lVar9 = (longlong)*(int *)(*param_1 + 4) + (longlong)param_1;
    plStack_70 = *(longlong **)(lVar9 + 0x48);
    local_78[0] = local_78[0] & 0xffffff00;
    (**(code **)(*(longlong *)p_Var4 + 0x48))
              (p_Var4,local_68,local_78,lVar9,*(undefined1 *)(lVar9 + 0x58),param_2);
    uVar8 = 0;
    if (local_68[0] != '\0') {
      uVar8 = 4;
    }
  }
  iVar1 = *(int *)(*param_1 + 4);
  uVar8 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
          uVar8 | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) & 0x17;
  *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10) = uVar8;
  uVar8 = uVar8 & *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x14);
  if (uVar8 != 0) {
    if ((uVar8 & 4) == 0) {
      pcVar7 = "ios_base::failbit set";
      if ((uVar8 & 2) == 0) {
        pcVar7 = "ios_base::eofbit set";
      }
    }
    else {
      pcVar7 = "ios_base::badbit set";
    }
    peVar6 = (error_code *)FUN_1400071e4((undefined4 *)local_68,1);
    std::ios_base::failure::failure(local_58,pcVar7,peVar6);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f448);
  }
  bVar3 = __uncaught_exception();
  if (!bVar3) {
    FUN_140004b20(local_88);
  }
  plVar2 = *(longlong **)((longlong)*(int *)(*local_88 + 4) + 0x48 + (longlong)local_88);
  if (plVar2 != (longlong *)0x0) {
    (**(code **)(*plVar2 + 0x10))();
  }
  return param_1;
}

