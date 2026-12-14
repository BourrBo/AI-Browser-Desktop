// FUN_14000f6d0 @ 14000f6d0

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong *
FUN_14000f6d0(undefined8 param_1,longlong *param_2,longlong *param_3,byte *param_4,longlong param_5,
             uint *param_6,undefined1 *param_7)

{
  longlong *plVar1;
  longlong lVar2;
  byte bVar3;
  char cVar4;
  uint uVar5;
  _Facet_base *p_Var6;
  undefined8 *puVar7;
  short ****ppppsVar8;
  ulonglong uVar9;
  undefined7 extraout_var;
  undefined8 ****ppppuVar10;
  byte *pbVar11;
  undefined1 auStackY_f8 [32];
  int local_c8 [2];
  byte *local_c0;
  short ***local_b8;
  undefined8 uStack_b0;
  ulonglong local_a8;
  ulonglong local_a0;
  undefined8 ***local_98;
  longlong *local_90;
  ulonglong local_88;
  ulonglong local_80;
  byte local_78 [32];
  ulonglong local_58;
  
  local_58 = DAT_140071348 ^ (ulonglong)auStackY_f8;
  local_c0 = param_4;
  if ((*(uint *)(param_5 + 0x18) & 0x4000) == 0) {
    local_90 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
    (**(code **)(*local_90 + 8))();
    pbVar11 = local_c0;
    bVar3 = FUN_14000d294(param_1,(char *)local_78,param_3,(longlong *)local_c0,
                          *(uint *)(param_5 + 0x18),(longlong)&local_98);
    if ((local_90 != (longlong *)0x0) &&
       (puVar7 = (undefined8 *)(**(code **)(*local_90 + 0x10))(), puVar7 != (undefined8 *)0x0)) {
      (**(code **)*puVar7)(puVar7,1);
    }
    if (local_78[0] == 0) {
      *param_7 = 0;
    }
    else {
      uVar5 = _Stolx(local_78,(longlong *)&local_c0,(uint)CONCAT71(extraout_var,bVar3),local_c8);
      if ((local_c0 == local_78) || (local_c8[0] != 0)) {
        *param_7 = 1;
      }
      else {
        *param_7 = uVar5 != 0;
        if (uVar5 < 2) goto LAB_14000f94f;
      }
    }
    *param_6 = 2;
  }
  else {
    plVar1 = *(longlong **)(*(longlong *)(param_5 + 0x40) + 8);
    local_90 = plVar1;
    (**(code **)(*plVar1 + 8))(plVar1);
    p_Var6 = FUN_1400094a4((longlong)&local_98);
    if ((plVar1 != (longlong *)0x0) &&
       (puVar7 = (undefined8 *)(**(code **)(*plVar1 + 0x10))(plVar1), puVar7 != (undefined8 *)0x0))
    {
      (**(code **)*puVar7)(puVar7,1);
    }
    uStack_b0 = 0;
    local_a8 = 1;
    local_a0 = 7;
    local_b8 = (short ***)0x0;
    (**(code **)(*(longlong *)p_Var6 + 0x30))(p_Var6,&local_98);
    ppppuVar10 = &local_98;
    if (7 < local_80) {
      ppppuVar10 = (undefined8 ****)local_98;
    }
    uVar9 = local_88;
    FID_conflict_append(&local_b8,ppppuVar10,local_88);
    FID_conflict__Tidy_deallocate((longlong *)&local_98);
    if (local_a8 < local_a0) {
      ppppsVar8 = &local_b8;
      if (7 < local_a0) {
        ppppsVar8 = (short ****)local_b8;
      }
      lVar2 = local_a8 * 2;
      local_a8 = local_a8 + 1;
      *(undefined4 *)((longlong)ppppsVar8 + lVar2) = 0;
    }
    else {
      FUN_140002980(&local_b8,1,uVar9 & 0xffffffffffffff00,0);
    }
    (**(code **)(*(longlong *)p_Var6 + 0x38))(p_Var6,&local_98);
    ppppuVar10 = &local_98;
    if (7 < local_80) {
      ppppuVar10 = (undefined8 ****)local_98;
    }
    FID_conflict_append(&local_b8,ppppuVar10,local_88);
    FID_conflict__Tidy_deallocate((longlong *)&local_98);
    pbVar11 = local_c0;
    ppppsVar8 = &local_b8;
    if (7 < local_a0) {
      ppppsVar8 = (short ****)local_b8;
    }
    uVar9 = FUN_1400081f0(param_3,(longlong *)local_c0,2,(short *)ppppsVar8,'\x01');
    if ((int)uVar9 == 0) {
      *param_7 = 0;
    }
    else if ((int)uVar9 == 1) {
      *param_7 = 1;
    }
    else {
      *param_7 = 0;
      *param_6 = 2;
    }
    if (7 < local_a0) {
      ppppsVar8 = (short ****)local_b8;
      if ((0xfff < local_a0 * 2 + 2) &&
         (ppppsVar8 = (short ****)local_b8[-1],
         0x1f < (ulonglong)((longlong)local_b8 + (-8 - (longlong)ppppsVar8)))) {
                    /* WARNING: Subroutine does not return */
        FUN_14002d050();
      }
      thunk_FUN_14002d0c8(ppppsVar8);
    }
  }
LAB_14000f94f:
  cVar4 = FUN_1400106e0(param_3,(longlong *)pbVar11);
  if (cVar4 != '\0') {
    *param_6 = *param_6 | 1;
  }
  lVar2 = param_3[1];
  *param_2 = *param_3;
  param_2[1] = lVar2;
  return param_2;
}

