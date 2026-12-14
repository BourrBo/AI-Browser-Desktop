// FUN_140013584 @ 140013584

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong FUN_140013584(byte *param_1,longlong param_2,ulonglong param_3,byte *param_4,
                      longlong param_5)

{
  byte *pbVar1;
  longlong lVar2;
  undefined1 auStack_158 [32];
  char local_138 [256];
  ulonglong local_38;
  
  local_38 = DAT_140071348 ^ (ulonglong)auStack_158;
  if ((param_5 == 0) || (param_2 == 0)) {
LAB_140013614:
    lVar2 = -1;
  }
  else {
    FUN_140028d10((undefined1 (*) [32])local_138,0,0x100);
    pbVar1 = param_4 + param_5;
    for (; param_4 != pbVar1; param_4 = param_4 + 1) {
      local_138[*param_4] = '\x01';
    }
    if (param_2 - 1U < param_3) {
      param_3 = param_2 - 1U;
    }
    pbVar1 = param_1 + param_3;
    while (local_138[*pbVar1] == '\0') {
      if (pbVar1 == param_1) goto LAB_140013614;
      pbVar1 = pbVar1 + -1;
    }
    lVar2 = (longlong)pbVar1 - (longlong)param_1;
  }
  return lVar2;
}

