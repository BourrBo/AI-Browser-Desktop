// FUN_140023784 @ 140023784

void FUN_140023784(undefined8 param_1,longlong param_2)

{
  longlong *plVar1;
  longlong lVar2;
  longlong local_2c8 [17];
  undefined **local_240 [12];
  longlong local_1e0 [17];
  undefined **local_158 [12];
  longlong local_f8 [17];
  undefined **local_70 [13];
  
  plVar1 = (longlong *)(param_2 + 0x88);
  FUN_140002e14(local_f8,1);
  if (7 < *(ulonglong *)(param_2 + 0xa0)) {
    plVar1 = (longlong *)*plVar1;
  }
  FUN_14000230c(local_f8,plVar1,*(ulonglong *)(param_2 + 0x98));
  FUN_140002e14(local_1e0,1);
  lVar2 = param_2 + 0x40;
  if (7 < *(ulonglong *)(param_2 + 0x58)) {
    lVar2 = *(longlong *)(param_2 + 0x40);
  }
  FUN_14000230c(local_1e0,lVar2,*(ulonglong *)(param_2 + 0x50));
  FUN_140002e14(local_2c8,1);
  lVar2 = param_2 + 0x20;
  if (7 < *(ulonglong *)(param_2 + 0x38)) {
    lVar2 = *(longlong *)(param_2 + 0x20);
  }
  FUN_14000230c(local_2c8,lVar2,*(ulonglong *)(param_2 + 0x30));
  plVar1 = FUN_140012e50(&DAT_1400730e0,"[");
  plVar1 = FUN_140013bfc(plVar1,(longlong)local_2c8);
  plVar1 = FUN_140012e50(plVar1,"] ");
  plVar1 = FUN_140013bfc(plVar1,(longlong)local_1e0);
  plVar1 = FUN_140012e50(plVar1,":");
  plVar1 = FUN_140013a40(plVar1,*(undefined4 *)(param_2 + 0x60));
  plVar1 = FUN_140012e50(plVar1,": ");
  plVar1 = FUN_140013bfc(plVar1,(longlong)local_f8);
  FUN_14001bc48(plVar1);
  FUN_140003a14((longlong)local_240);
  local_240[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_240);
  FUN_140003a14((longlong)local_158);
  local_158[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_158);
  FUN_140003a14((longlong)local_70);
  local_70[0] = std::ios_base::vftable;
  std::ios_base::_Ios_base_dtor((ios_base *)local_70);
  return;
}

