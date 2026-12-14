// FUN_1400127c8 @ 1400127c8

undefined1 FUN_1400127c8(longlong param_1,undefined1 param_2)

{
  longlong *plVar1;
  undefined1 uVar2;
  _Facet_base *p_Var3;
  undefined8 *puVar4;
  undefined7 in_register_00000011;
  undefined1 local_18 [8];
  longlong *local_10;
  
  plVar1 = *(longlong **)(*(longlong *)(param_1 + 0x40) + 8);
  local_10 = plVar1;
  (**(code **)(*plVar1 + 8))(plVar1);
  p_Var3 = FUN_140009174((longlong)local_18);
  uVar2 = (**(code **)(*(longlong *)p_Var3 + 0x40))(p_Var3,CONCAT71(in_register_00000011,param_2));
  if (plVar1 != (longlong *)0x0) {
    puVar4 = (undefined8 *)(**(code **)(*plVar1 + 0x10))(plVar1);
    if (puVar4 != (undefined8 *)0x0) {
      (**(code **)*puVar4)(puVar4,1);
    }
  }
  return uVar2;
}

