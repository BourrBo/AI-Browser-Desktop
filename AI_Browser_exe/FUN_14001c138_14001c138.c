// FUN_14001c138 @ 14001c138

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

void FUN_14001c138(longlong *param_1)

{
  longlong *plVar1;
  undefined8 *puVar2;
  undefined1 (*pauVar3) [32];
  longlong *plVar4;
  undefined8 *puVar5;
  undefined1 (*pauVar6) [32];
  undefined1 auStackY_158 [32];
  longlong local_128 [17];
  undefined **local_a0 [12];
  longlong local_40 [4];
  ulonglong local_20;
  
  local_20 = DAT_140071348 ^ (ulonglong)auStackY_158;
  plVar1 = param_1 + 0xb;
  if ((char)param_1[0xf] != '\0') {
    FUN_140002e14(local_128,1);
    FUN_1400012f0(local_128,"Exiting ");
    plVar4 = plVar1;
    if (7 < (ulonglong)param_1[0xe]) {
      plVar4 = (longlong *)*plVar1;
    }
    FUN_14000230c(local_128,plVar4,param_1[0xd]);
    FUN_1400012f0(local_128," (entered at ");
    pauVar6 = (undefined1 (*) [32])(param_1 + 2);
    puVar2 = FUN_140018ac4(local_40,(ushort *)pauVar6);
    puVar5 = puVar2;
    if (7 < (ulonglong)puVar2[3]) {
      puVar5 = (undefined8 *)*puVar2;
    }
    FUN_14000230c(local_128,puVar5,puVar2[2]);
    FUN_1400012f0(local_128,":");
    FUN_140009d98(local_128,(int)param_1[6]);
    FUN_1400012f0(local_128,")");
    pauVar3 = (undefined1 (*) [32])(param_1 + 7);
    if (7 < (ulonglong)param_1[10]) {
      pauVar3 = *(undefined1 (**) [32])*pauVar3;
    }
    if (7 < (ulonglong)param_1[5]) {
      pauVar6 = *(undefined1 (**) [32])*pauVar6;
    }
    FUN_140006fb4(*param_1,(int)param_1[1],pauVar6,0,pauVar3,(longlong)local_128);
    FUN_140003a14((longlong)local_a0);
    local_a0[0] = std::ios_base::vftable;
    std::ios_base::_Ios_base_dtor((ios_base *)local_a0);
    FID_conflict__Tidy_deallocate(local_40);
  }
  FID_conflict__Tidy_deallocate(plVar1);
  FID_conflict__Tidy_deallocate(param_1 + 7);
  FID_conflict__Tidy_deallocate(param_1 + 2);
  return;
}

