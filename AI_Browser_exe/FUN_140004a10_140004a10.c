// FUN_140004a10 @ 140004a10

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

undefined8 *
FUN_140004a10(undefined8 *param_1,undefined4 *param_2,
             basic_string<char,std::char_traits<char>,std::allocator<char>_> *param_3)

{
  size_t sVar1;
  char ****ppppcVar2;
  undefined1 auStack_78 [40];
  basic_string<char,std::char_traits<char>,std::allocator<char>_> *local_50;
  char ***local_48 [2];
  __uint64 local_38;
  ulonglong local_30;
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_78;
  local_50 = param_3;
  if (*(longlong *)(param_3 + 0x10) != 0) {
    sVar1 = strlen(": ");
    std::basic_string<char,std::char_traits<char>,std::allocator<char>_>::append(param_3,": ",sVar1)
    ;
  }
  (**(code **)(**(longlong **)(param_2 + 2) + 0x10))(*(longlong **)(param_2 + 2),local_48,*param_2);
  ppppcVar2 = local_48;
  if (0xf < local_30) {
    ppppcVar2 = (char ****)local_48[0];
  }
  std::basic_string<char,std::char_traits<char>,std::allocator<char>_>::append
            (param_3,(char *)ppppcVar2,local_38);
  if (0xf < local_30) {
    ppppcVar2 = (char ****)local_48[0];
    if ((0xfff < local_30 + 1) &&
       (ppppcVar2 = (char ****)local_48[0][-1],
       (char *)0x1f < (char *)((longlong)local_48[0] + (-8 - (longlong)ppppcVar2)))) {
                    /* WARNING: Subroutine does not return */
      FUN_14002d050();
    }
    thunk_FUN_14002d0c8(ppppcVar2);
  }
  *param_1 = 0;
  param_1[1] = 0;
  param_1[2] = 0;
  param_1[3] = 0;
  FUN_140027850(param_1,(undefined8 *)param_3,0x20);
  *(undefined8 *)(param_3 + 0x10) = 0;
  *(undefined8 *)(param_3 + 0x10) = 0;
  *(undefined8 *)(param_3 + 0x18) = 0xf;
  *param_3 = (basic_string<char,std::char_traits<char>,std::allocator<char>_>)0x0;
  return param_1;
}

