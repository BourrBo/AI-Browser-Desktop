// FUN_140018910 @ 140018910

/* WARNING: Function: __security_check_cookie replaced with injection: security_check_cookie */

longlong FUN_140018910(ushort *param_1,longlong param_2,ulonglong param_3,ushort *param_4,
                      longlong param_5)

{
  ushort *puVar1;
  ushort *puVar2;
  longlong lVar3;
  undefined1 auStack_148 [32];
  char local_128 [256];
  ulonglong local_28;
  
  local_28 = DAT_140071348 ^ (ulonglong)auStack_148;
  if ((param_5 != 0) && (param_2 != 0)) {
    FUN_140028d10((undefined1 (*) [32])local_128,0,0x100);
    for (puVar1 = param_4; puVar1 != param_4 + param_5; puVar1 = puVar1 + 1) {
      if (0xff < *puVar1) {
        if (param_2 - 1U < param_3) {
          param_3 = param_2 - 1U;
        }
        puVar1 = param_1 + param_3;
        do {
          if (param_5 != 0) {
            puVar2 = param_4;
            lVar3 = param_5;
            do {
              if (*puVar2 == *puVar1) {
                if (puVar2 != (ushort *)0x0) {
                  return (longlong)puVar1 - (longlong)param_1 >> 1;
                }
                break;
              }
              puVar2 = puVar2 + 1;
              lVar3 = lVar3 + -1;
            } while (lVar3 != 0);
          }
          if (puVar1 == param_1) {
            return -1;
          }
          puVar1 = puVar1 + -1;
        } while( true );
      }
      local_128[(byte)*puVar1] = '\x01';
    }
    if (param_2 - 1U < param_3) {
      param_3 = param_2 - 1U;
    }
    puVar1 = param_1 + param_3;
    while( true ) {
      if ((*puVar1 < 0x100) && (local_128[*puVar1] != '\0')) {
        return (longlong)puVar1 - (longlong)param_1 >> 1;
      }
      if (puVar1 == param_1) break;
      puVar1 = puVar1 + -1;
    }
  }
  return -1;
}

