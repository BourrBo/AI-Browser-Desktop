// _errcode @ 14004071c

/* Library Function - Single Match
    _errcode
   
   Library: Visual Studio */

int _errcode(uint param_1)

{
  int iVar1;
  
  if ((param_1 & 0x20) == 0) {
    if ((param_1 & 8) == 0) {
      if ((param_1 & 4) == 0) {
        if ((param_1 & 1) == 0) {
          iVar1 = (param_1 & 2) * 2;
        }
        else {
          iVar1 = 3;
        }
      }
      else {
        iVar1 = 2;
      }
    }
    else {
      iVar1 = 1;
    }
  }
  else {
    iVar1 = 5;
  }
  return iVar1;
}

