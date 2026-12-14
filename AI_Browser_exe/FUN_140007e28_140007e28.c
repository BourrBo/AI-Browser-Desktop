// FUN_140007e28 @ 140007e28

longlong * FUN_140007e28(longlong *param_1,undefined8 param_2)

{
  int iVar1;
  longlong *plVar2;
  ulonglong uVar3;
  _Facet_base *p_Var4;
  undefined8 *puVar5;
  error_code *peVar6;
  char *pcVar7;
  uint uVar8;
  uint local_res18 [4];
  undefined8 local_a8;
  uint uStack_a0;
  longlong local_98;
  uint uStack_90;
  longlong *local_88;
  char local_80;
  undefined1 local_78 [8];
  longlong *local_70;
  undefined4 local_68 [4];
  failure local_58 [48];
  
  local_res18[0] = 0;
  plVar2 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
  local_88 = param_1;
  if (plVar2 != (longlong *)0x0) {
    (**(code **)(*plVar2 + 8))();
  }
  uVar3 = FUN_14000e0fc(param_1,'\0');
  local_80 = (char)uVar3;
  if (local_80 != '\0') {
    local_a8 = 0;
    uStack_a0 = CONCAT31(uStack_a0._1_3_,1);
    uStack_a0 = uStack_a0 & 0xffff;
    local_98 = *(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
    uStack_90 = CONCAT31(uStack_90._1_3_,local_98 == 0);
    uStack_90 = uStack_90 & 0xffff;
    plVar2 = *(longlong **)
              (*(longlong *)((longlong)*(int *)(*param_1 + 4) + 0x40 + (longlong)param_1) + 8);
    local_70 = plVar2;
    (**(code **)(*plVar2 + 8))(plVar2);
    iVar1 = *(int *)(*param_1 + 4);
    p_Var4 = FUN_140009284((longlong)local_78);
    (**(code **)(*(longlong *)p_Var4 + 0x50))
              (p_Var4,local_68,&local_98,&local_a8,(longlong)iVar1 + (longlong)param_1,local_res18,
               param_2);
    if ((plVar2 != (longlong *)0x0) &&
       (puVar5 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2), puVar5 != (undefined8 *)0x0))
    {
      (**(code **)*puVar5)(puVar5,1);
    }
  }
  iVar1 = *(int *)(*param_1 + 4);
  uVar8 = ~-(uint)(*(longlong *)((longlong)param_1 + (longlong)iVar1 + 0x48) != 0) & 4 |
          (local_res18[0] | *(uint *)((longlong)param_1 + (longlong)iVar1 + 0x10)) & 0x17;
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
    peVar6 = (error_code *)FUN_1400071e4(local_68,1);
    std::ios_base::failure::failure(local_58,pcVar7,peVar6);
                    /* WARNING: Subroutine does not return */
    _CxxThrowException(local_58,(ThrowInfo *)&DAT_14006f448);
  }
  plVar2 = *(longlong **)((longlong)*(int *)(*param_1 + 4) + 0x48 + (longlong)param_1);
  if (plVar2 != (longlong *)0x0) {
    (**(code **)(*plVar2 + 0x10))();
  }
  return param_1;
}

