// FUN_140003348 @ 140003348

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 * FUN_140003348(undefined8 *param_1,undefined8 *param_2,undefined8 *param_3)

{
  undefined8 uVar1;
  undefined8 uVar2;
  LPVOID pvVar3;
  undefined8 *puVar4;
  undefined1 auStack_98 [32];
  undefined8 *local_78;
  undefined8 uStack_70;
  undefined8 local_68;
  undefined8 uStack_60;
  undefined8 local_58;
  undefined8 local_50;
  LPVOID local_48 [3];
  ulonglong local_30;
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_98;
  local_58 = 0;
  local_50 = 0;
  local_68 = 0;
  uStack_60 = 0;
  puVar4 = param_3;
  if (0xf < (ulonglong)param_3[3]) {
    puVar4 = (undefined8 *)*param_3;
  }
  local_78 = param_1;
  FUN_140001a3c(&local_68,puVar4,param_3[2]);
  local_78 = (undefined8 *)*param_2;
  uStack_70 = param_2[1];
  local_78 = FUN_140004a10(local_48,(undefined4 *)&local_78,
                           (basic_string<char,std::char_traits<char>,std::allocator<char>_> *)
                           &local_68);
  if (0xf < (ulonglong)local_78[3]) {
    local_78 = (undefined8 *)*local_78;
  }
  *param_1 = std::exception::vftable;
  uStack_70 = CONCAT71(uStack_70._1_7_,1);
  param_1[1] = 0;
  param_1[2] = 0;
  __std_exception_copy((longlong *)&local_78,param_1 + 1);
  *param_1 = std::runtime_error::vftable;
  if (0xf < local_30) {
    pvVar3 = local_48[0];
    if ((0xfff < local_30 + 1) &&
       (pvVar3 = *(LPVOID *)((longlong)local_48[0] + -8),
       0x1f < (ulonglong)((longlong)local_48[0] + (-8 - (longlong)pvVar3)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(pvVar3);
  }
  uVar1 = *param_2;
  uVar2 = param_2[1];
  *param_1 = std::_System_error::vftable;
  param_1[3] = uVar1;
  param_1[4] = uVar2;
  return param_1;
}

