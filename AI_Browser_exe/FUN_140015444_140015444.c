// FUN_140015444 @ 140015444

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */
/* WARNING: Type propagation algorithm not settling */

undefined8 *
FUN_140015444(longlong *param_1,undefined8 *param_2,undefined8 *param_3,longlong param_4,
             byte param_5,char param_6)

{
  longlong *plVar1;
  undefined8 uVar2;
  _Facet_base *p_Var3;
  undefined8 *puVar4;
  byte *******pppppppbVar5;
  ulonglong uVar6;
  longlong lVar7;
  undefined1 auStackY_d8 [32];
  undefined8 local_a8;
  longlong *plStack_a0;
  byte *******local_90;
  undefined8 uStack_88;
  ulonglong local_80;
  ulonglong local_78;
  undefined8 local_70 [4];
  ulonglong local_50;
  
  local_50 = DAT_140071348 ^ (ulonglong)auStackY_d8;
  if ((*(uint *)(param_4 + 0x18) & 0x4000) == 0) {
    local_a8 = *param_3;
    plStack_a0 = (longlong *)param_3[1];
    (**(code **)(*param_1 + 0x48))(*(undefined4 *)param_3,param_2,&local_a8);
    return param_2;
  }
  plVar1 = *(longlong **)(*(longlong *)(param_4 + 0x40) + 8);
  plStack_a0 = plVar1;
  (**(code **)(*plVar1 + 8))(plVar1);
  p_Var3 = FUN_140013748((longlong)&local_a8);
  if ((plVar1 != (longlong *)0x0) &&
     (puVar4 = (undefined8 *)(**(code **)(*plVar1 + 0x10))(plVar1), puVar4 != (undefined8 *)0x0)) {
    (**(code **)*puVar4)(puVar4,1);
  }
  uVar6 = 0;
  uStack_88 = 0;
  local_78 = 0xf;
  local_90 = (byte *******)0x0;
  local_80 = uVar6;
  if (param_6 == '\0') {
    (**(code **)(*(longlong *)p_Var3 + 0x30))(p_Var3,local_70);
    if (local_78 < 0x10) goto LAB_140015591;
    pppppppbVar5 = local_90;
    if ((0xfff < local_78 + 1) &&
       (pppppppbVar5 = (byte *******)local_90[-1],
       0x1f < (ulonglong)((longlong)local_90 + (-8 - (longlong)pppppppbVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
  }
  else {
    (**(code **)(*(longlong *)p_Var3 + 0x38))();
    if (local_78 < 0x10) goto LAB_140015591;
    pppppppbVar5 = local_90;
    if ((0xfff < local_78 + 1) &&
       (pppppppbVar5 = (byte *******)local_90[-1],
       0x1f < (ulonglong)((longlong)local_90 + (-8 - (longlong)pppppppbVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
  }
  thunk_FUN_14002d0c8(pppppppbVar5);
LAB_140015591:
  local_78 = 0xf;
  local_90 = (byte *******)((ulonglong)local_90 & 0xffffffffffffff00);
  local_80 = uVar6;
  FUN_140027850(&local_90,local_70,0x20);
  uVar6 = *(ulonglong *)(param_4 + 0x28);
  if (((longlong)uVar6 < 1) || (uVar6 <= local_80)) {
    lVar7 = 0;
  }
  else {
    lVar7 = uVar6 - local_80;
  }
  if ((*(uint *)(param_4 + 0x18) & 0x1c0) != 0x40) {
    local_a8 = *param_3;
    plStack_a0 = (longlong *)param_3[1];
    puVar4 = FUN_1400149ec(param_1,local_70,&local_a8,param_5,lVar7);
    uVar2 = puVar4[1];
    *param_3 = *puVar4;
    param_3[1] = uVar2;
    lVar7 = 0;
  }
  local_a8 = *param_3;
  plStack_a0 = (longlong *)param_3[1];
  pppppppbVar5 = (byte *******)&local_90;
  if (0xf < local_78) {
    pppppppbVar5 = local_90;
  }
  puVar4 = FUN_140014938(param_1,local_70,&local_a8,(byte *)pppppppbVar5,local_80);
  local_a8 = *puVar4;
  plStack_a0 = (longlong *)puVar4[1];
  *(undefined8 *)(param_4 + 0x28) = 0;
  FUN_1400149ec(param_1,param_2,&local_a8,param_5,lVar7);
  if (0xf < local_78) {
    pppppppbVar5 = local_90;
    if ((0xfff < local_78 + 1) &&
       (pppppppbVar5 = (byte *******)local_90[-1],
       0x1f < (ulonglong)((longlong)local_90 + (-8 - (longlong)pppppppbVar5)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pppppppbVar5);
  }
  return param_2;
}

