// FUN_14000e350 @ 14000e350

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Globals starting with '_' overlap smaller symbols at the same address */

undefined8 *
FUN_14000e350(undefined8 param_1,undefined8 *param_2,undefined8 *param_3,longlong param_4,
             short param_5,char *param_6,ulonglong param_7)

{
  char cVar1;
  longlong *plVar2;
  ulonglong uVar3;
  LPVOID pvVar4;
  ulonglong uVar5;
  undefined2 uVar6;
  uint uVar7;
  undefined8 *puVar8;
  _Facet_base *p_Var9;
  short ****ppppsVar10;
  undefined8 *puVar11;
  LPVOID pvVar12;
  ulonglong uVar13;
  char *pcVar14;
  longlong lVar15;
  undefined1 auStackY_e8 [32];
  _Facet_base *local_a8;
  longlong *plStack_a0;
  undefined8 local_98 [2];
  undefined8 *local_88;
  short ***local_80;
  undefined8 uStack_78;
  ulonglong local_70;
  ulonglong local_68;
  char local_60;
  undefined7 uStack_5f;
  undefined8 local_50;
  ulonglong uStack_48;
  ulonglong local_40;
  
  local_40 = DAT_140071348 ^ (ulonglong)auStackY_e8;
  if ((param_7 == 0) || ((*param_6 - 0x2bU & 0xfd) != 0)) {
    uVar13 = 0;
  }
  else {
    uVar13 = 1;
  }
  if (((((*(uint *)(param_4 + 0x18) & 0xe00) == 0x800) && (uVar13 + 2 <= param_7)) &&
      (param_6[uVar13] == '0')) && ((param_6[uVar13 + 1] + 0xa8U & 0xdf) == 0)) {
    uVar13 = uVar13 + 2;
  }
  plVar2 = *(longlong **)(*(longlong *)(param_4 + 0x40) + 8);
  plStack_a0 = plVar2;
  local_88 = param_2;
  (**(code **)(*plVar2 + 8))(plVar2);
  local_a8 = FUN_140002bf4((longlong)&local_a8);
  if (plVar2 != (longlong *)0x0) {
    puVar8 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2);
    if (puVar8 != (undefined8 *)0x0) {
      (**(code **)*puVar8)(puVar8);
    }
  }
  local_80 = (short ***)0x0;
  uStack_78 = 0;
  local_70 = 0;
  local_68 = 0;
  FUN_1400080e8(&local_80,0,param_7);
  ppppsVar10 = &local_80;
  if (7 < local_68) {
    ppppsVar10 = (short ****)local_80;
  }
  (**(code **)(*(longlong *)local_a8 + 0x58))(local_a8,param_6,param_6 + param_7,ppppsVar10);
  plVar2 = *(longlong **)(*(longlong *)(param_4 + 0x40) + 8);
  plStack_a0 = plVar2;
  (**(code **)(*plVar2 + 8))(plVar2);
  p_Var9 = FUN_1400094a4((longlong)&local_a8);
  if (plVar2 != (longlong *)0x0) {
    puVar8 = (undefined8 *)(**(code **)(*plVar2 + 0x10))(plVar2);
    if (puVar8 != (undefined8 *)0x0) {
      (**(code **)*puVar8)(puVar8,1);
    }
  }
  (**(code **)(*(longlong *)p_Var9 + 0x28))(p_Var9,&local_60);
  pcVar14 = &local_60;
  if (0xf < uStack_48) {
    pcVar14 = (char *)CONCAT71(uStack_5f,local_60);
  }
  if ((byte)(*pcVar14 - 1U) < 0x7e) {
    uVar6 = (**(code **)(*(longlong *)p_Var9 + 0x20))(p_Var9);
    while (((cVar1 = *pcVar14, cVar1 != '\x7f' && ('\0' < cVar1)) &&
           ((ulonglong)(longlong)cVar1 < param_7 - uVar13))) {
      param_7 = param_7 - (longlong)cVar1;
      FUN_140011160((longlong *)&local_80,param_7,1,uVar6);
      if ('\0' < pcVar14[1]) {
        pcVar14 = pcVar14 + 1;
      }
    }
  }
  uVar5 = local_70;
  uVar3 = *(ulonglong *)(param_4 + 0x28);
  if (((longlong)uVar3 < 1) || (uVar3 <= local_70)) {
    lVar15 = 0;
  }
  else {
    lVar15 = uVar3 - local_70;
  }
  uVar7 = *(uint *)(param_4 + 0x18) & 0x1c0;
  local_a8 = (_Facet_base *)*param_3;
  plStack_a0 = (longlong *)param_3[1];
  if (uVar7 == 0x40) {
    ppppsVar10 = &local_80;
    if (7 < local_68) {
      ppppsVar10 = (short ****)local_80;
    }
    puVar8 = FUN_14000e72c(param_1,local_98,&local_a8,(short *)ppppsVar10,uVar13);
  }
  else if (uVar7 == 0x100) {
    ppppsVar10 = &local_80;
    if (7 < local_68) {
      ppppsVar10 = (short ****)local_80;
    }
    puVar8 = FUN_14000e72c(param_1,local_98,&local_a8,(short *)ppppsVar10,uVar13);
    local_a8 = (_Facet_base *)*puVar8;
    plStack_a0 = (longlong *)puVar8[1];
    puVar8 = FUN_14000e7e0(param_1,local_98,&local_a8,param_5,lVar15);
    lVar15 = 0;
  }
  else {
    puVar8 = FUN_14000e7e0(param_1,local_98,&local_a8,param_5,lVar15);
    lVar15 = 0;
    local_a8 = (_Facet_base *)*puVar8;
    plStack_a0 = (longlong *)puVar8[1];
    ppppsVar10 = &local_80;
    if (7 < local_68) {
      ppppsVar10 = (short ****)local_80;
    }
    puVar8 = FUN_14000e72c(param_1,local_98,&local_a8,(short *)ppppsVar10,uVar13);
  }
  local_a8 = (_Facet_base *)*puVar8;
  plStack_a0 = (longlong *)puVar8[1];
  *param_3 = local_a8;
  param_3[1] = plStack_a0;
  ppppsVar10 = &local_80;
  if (7 < local_68) {
    ppppsVar10 = (short ****)local_80;
  }
  puVar11 = FUN_14000e72c(param_1,local_98,&local_a8,(short *)((longlong)ppppsVar10 + uVar13 * 2),
                          uVar5 - uVar13);
  puVar8 = local_88;
  local_a8 = (_Facet_base *)*puVar11;
  plStack_a0 = (longlong *)puVar11[1];
  *(undefined8 *)(param_4 + 0x28) = 0;
  FUN_14000e7e0(param_1,local_88,&local_a8,param_5,lVar15);
  if (0xf < uStack_48) {
    pvVar4 = (LPVOID)CONCAT71(uStack_5f,local_60);
    pvVar12 = pvVar4;
    if ((0xfff < uStack_48 + 1) &&
       (pvVar12 = *(LPVOID *)((longlong)pvVar4 + -8),
       0x1f < (ulonglong)((longlong)pvVar4 + (-8 - (longlong)pvVar12)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar12);
  }
  local_50 = _DAT_140056300;
  uStack_48 = _UNK_140056308;
  local_60 = '\0';
  if (7 < local_68) {
    ppppsVar10 = (short ****)local_80;
    if ((0xfff < local_68 * 2 + 2) &&
       (ppppsVar10 = (short ****)local_80[-1],
       0x1f < (ulonglong)((longlong)local_80 + (-8 - (longlong)ppppsVar10)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppsVar10);
  }
  return puVar8;
}

